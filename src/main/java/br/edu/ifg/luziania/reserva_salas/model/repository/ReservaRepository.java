package br.edu.ifg.luziania.reserva_salas.model.repository;


import br.edu.ifg.luziania.reserva_salas.model.entity.Reserva;
import br.edu.ifg.luziania.reserva_salas.model.entity.Sala;
import br.edu.ifg.luziania.reserva_salas.model.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    // Busca todas as reservas de um usuário específico
    List<Reserva> findByUsuario(Usuario usuario);

    // Busca ocupação de uma sala em uma data específica
    List<Reserva> findBySalaAndData(Sala sala, LocalDate data);

    // Lista todas as reservas ordenadas para o cronograma
    List<Reserva> findAllByOrderByDataAscTurnoAsc();

    // Verifica se já existe reserva aprovada ou pendente para aquele horário
    boolean existsBySalaAndDataAndTurnoAndStatusNot(Sala sala, LocalDate data, String turno, String status);
}