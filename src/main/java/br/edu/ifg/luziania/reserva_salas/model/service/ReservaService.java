package br.edu.ifg.luziania.reserva_salas.model.service;

import br.edu.ifg.luziania.reserva_salas.model.entity.Reserva;
import br.edu.ifg.luziania.reserva_salas.model.entity.Convite;
import br.edu.ifg.luziania.reserva_salas.model.entity.Usuario;
import br.edu.ifg.luziania.reserva_salas.model.repository.ReservaRepository;
import br.edu.ifg.luziania.reserva_salas.model.repository.ConviteRepository;
import br.edu.ifg.luziania.reserva_salas.model.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ReservaService {

    @Autowired private ReservaRepository reservaRepository;
    @Autowired private ConviteRepository conviteRepository;
    @Autowired private UsuarioRepository usuarioRepository;
    @Autowired private AuditoriaService auditoriaService;

    /**
     * Registra uma nova intenção de agendamento na base de dados após validar choque de horários.
     */
    @Transactional
    public Reserva solicitarReserva(Reserva reserva, List<Long> convidadosIds) {
        // Validação de consistência temporal na grade (Garante vaga única)
        boolean ocupada = reservaRepository.existsBySalaAndDataAndTurnoAndStatusNot(
                reserva.getSala(), reserva.getData(), reserva.getTurno(), "RECUSADA"
        );
        if (ocupada) {
            throw new RuntimeException("A sala já possui uma reserva ativa ou pendente para este horário.");
        }

        reserva.setStatus("PENDENTE");
        Reserva novaReserva = reservaRepository.save(reserva);

        // Geração da malha de convites vinculados para alunos/professores
        if (convidadosIds != null) {
            for (Long convidadoId : convidadosIds) {
                Usuario convidado = usuarioRepository.findById(convidadoId)
                        .orElseThrow(() -> new RuntimeException("Convidado não localizado."));
                Convite c = new Convite();
                c.setReserva(novaReserva);
                c.setConvidado(convidado);
                c.setStatus("PENDENTE");
                conviteRepository.save(c);
            }
        }

        // AUDITORIA: Registra a criação vinculada à matrícula do solicitante original
        String detalhes = "SOLICITAÇÃO: Criou intenção de reserva para a sala " + novaReserva.getSala().getNome() + " no turno " + novaReserva.getTurno();
        auditoriaService.registrarAcao(detalhes, novaReserva.getUsuario().getMatricula());

        return novaReserva;
    }

    /**
     * Homologa e aprova uma reserva pendente na fila de triagem.
     */
    @Transactional
    public Reserva aprovarReserva(Long id, String matriculaAdmin) {
        Reserva r = reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva não encontrada."));
        r.setStatus("APROVADA");
        Reserva salva = reservaRepository.save(r);

        // AUDITORIA: Registra o ato administrativo usando a matrícula do gestor logado (Ex: Maria)
        String detalhes = "HOMOLOGAÇÃO: Aprovou a reserva da sala " + salva.getSala().getNome() + " (Data: " + salva.getData() + ")";
        auditoriaService.registrarAcao(detalhes, matriculaAdmin);

        return salva;
    }

    /**
     * Recusa uma reserva justificando o motivo e limpando os convites órfãos para evitar poluição visual.
     */
    @Transactional
    public Reserva recusarReserva(Long id, String motivo, String matriculaAdmin) {
        if (motivo == null || motivo.trim().isEmpty()) {
            throw new RuntimeException("A justificativa de recusa é obrigatória para fins de auditoria.");
        }

        Reserva r = reservaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reserva não encontrada."));
        r.setStatus("RECUSADA");
        r.setJustificativaAdmin(motivo);
        Reserva salva = reservaRepository.save(r);

        // REGRA DE INTEGRIDADE: Localiza todos os convites pendentes/aceitos desta reserva e os expurga do H2
        List<Convite> convitesDaReserva = conviteRepository.findByReserva(salva);
        if (convitesDaReserva != null && !convitesDaReserva.isEmpty()) {
            conviteRepository.deleteAll(convitesDaReserva);
        }

        // AUDITORIA: Registra a rejeição motivada e a revogação coletiva de convites na matrícula do administrador ativo
        String detalhes = "REJEIÇÃO: Recusou reserva da sala " + salva.getSala().getNome() + ". Motivo: " + motivo + " | Nota: Todos os convites vinculados foram limpos da base.";
        auditoriaService.registrarAcao(detalhes, matriculaAdmin);

        return salva;
    }

    /**
     * Altera o status do convite individual e armazena a resposta na trilha histórica.
     */
    @Transactional
    public void responderConvite(Long conviteId, String acao, String motivo) {
        Convite c = conviteRepository.findById(conviteId)
                .orElseThrow(() -> new RuntimeException("Convite não encontrado."));

        String acaoUpper = acao.toUpperCase();
        if (!"ACEITO".equals(acaoUpper) && !"RECUSADO".equals(acaoUpper)) {
            throw new RuntimeException("Ação de convite inválida.");
        }

        c.setStatus(acaoUpper);
        conviteRepository.save(c);

        // REGRA DE AUDITORIA: Captura a aceitação ou recusa e sua respectiva justificativa
        String detalhesAcao = "CONVITE: " + c.getConvidado().getNome() + " alterou o status do convite para " + acaoUpper + " (Sala: " + c.getReserva().getSala().getNome() + ")";
        if ("RECUSADO".equals(acaoUpper) && motivo != null && !motivo.trim().isEmpty()) {
            detalhesAcao += " | Justificativa do Convidado: " + motivo;
        }

        // AUDITORIA: Atribui o log de movimentação de convite à matrícula do aluno/professor convidado
        auditoriaService.registrarAcao(detalhesAcao, c.getConvidado().getMatricula());
    }
}