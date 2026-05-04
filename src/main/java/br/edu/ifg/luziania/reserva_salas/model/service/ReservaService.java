package br.edu.ifg.luziania.reserva_salas.model.service;

import br.edu.ifg.luziania.reserva_salas.model.entity.Convite;
import br.edu.ifg.luziania.reserva_salas.model.entity.Reserva;
import br.edu.ifg.luziania.reserva_salas.model.entity.Usuario;
import br.edu.ifg.luziania.reserva_salas.model.repository.ConviteRepository;
import br.edu.ifg.luziania.reserva_salas.model.repository.ReservaRepository;
import br.edu.ifg.luziania.reserva_salas.model.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class ReservaService {

    @Autowired private ReservaRepository reservaRepository;
    @Autowired private UsuarioRepository usuarioRepository;
    @Autowired private ConviteRepository conviteRepository;

    public Reserva solicitarReserva(Reserva reserva, List<Long> convidadosIds) {
        // 1. Valida o limite de 2 reservas POR DIA
        validarLimiteDiario(reserva.getUsuario(), reserva.getData());

        // 2. Verifica se a sala já está ocupada naquele turno
        boolean ocupada = reservaRepository.existsBySalaAndDataAndTurnoAndStatusNot(
                reserva.getSala(), reserva.getData(), reserva.getTurno(), "RECUSADA");

        if (ocupada) {
            throw new RuntimeException("Este horário já está ocupado ou aguardando aprovação.");
        }

        reserva.setStatus("PENDENTE");
        Reserva reservaSalva = reservaRepository.save(reserva);

        // 3. Processa os convites se houver convidados selecionados
        if (convidadosIds != null && !convidadosIds.isEmpty()) {
            for (Long convidadoId : convidadosIds) {
                Usuario convidado = usuarioRepository.findById(convidadoId).orElse(null);
                if (convidado != null) {
                    Convite convite = new Convite();
                    convite.setReserva(reservaSalva);
                    convite.setConvidado(convidado);
                    convite.setStatus("PENDENTE");
                    conviteRepository.save(convite);
                }
            }
        }

        return reservaSalva;
    }

    private void validarLimiteDiario(Usuario usuario, LocalDate data) {
        // Busca todas as reservas do usuário e filtra apenas as da mesma data em memória
        List<Reserva> reservasUsuario = reservaRepository.findByUsuario(usuario);

        long totalNoDia = reservasUsuario.stream()
                .filter(r -> r.getData().equals(data)) // Compara com a data da nova solicitação
                .filter(r -> !r.getStatus().equals("RECUSADA"))
                .count();

        if (totalNoDia >= 2) {
            throw new RuntimeException("Limite atingido! Você só pode realizar até 2 reservas para o dia " + data);
        }
    }

    public Reserva aprovarReserva(Long id) {
        Reserva r = reservaRepository.findById(id).orElseThrow();
        r.setStatus("APROVADA");
        return reservaRepository.save(r);
    }

    public Reserva recusarReserva(Long id, String motivo) {
        Reserva r = reservaRepository.findById(id).orElseThrow();
        r.setStatus("RECUSADA");
        r.setJustificativaAdmin(motivo);
        return reservaRepository.save(r);
    }
}