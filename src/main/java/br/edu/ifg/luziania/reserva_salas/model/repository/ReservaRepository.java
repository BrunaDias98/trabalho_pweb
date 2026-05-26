package br.edu.ifg.luziania.reserva_salas.model.repository;

import br.edu.ifg.luziania.reserva_salas.model.entity.Reserva;
import br.edu.ifg.luziania.reserva_salas.model.entity.Sala;
import br.edu.ifg.luziania.reserva_salas.model.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {

    // Busca todas as reservas de um usuário específico (onde ele é o dono)
    List<Reserva> findByUsuario(Usuario usuario);

    // Busca ocupação de uma sala em uma data específica
    List<Reserva> findBySalaAndData(Sala sala, LocalDate data);

    // Lista todas as reservas ordenadas para o cronograma geral do Admin
    List<Reserva> findAllByOrderByDataAscTurnoAsc();

    // Verifica se já existe reserva aprovada ou pendente para aquele horário
    boolean existsBySalaAndDataAndTurnoAndStatusNot(Sala sala, LocalDate data, String turno, String status);

    /**
     * REGRA DE PRIVACIDADE:
     * Busca todas as reservas onde o usuário é o solicitante (dono)
     * OU onde ele foi adicionado como convidado e já alterou o status para 'ACEITO'.
     */
    @Query("SELECT DISTINCT r FROM Reserva r " +
            "LEFT JOIN Convite c ON c.reserva.id = r.id " +
            "WHERE r.usuario.id = :usuarioId " +
            "OR (c.convidado.id = :usuarioId AND c.status = 'ACEITO') " +
            "ORDER BY r.data ASC, r.turno ASC")
    List<Reserva> buscarReservasVisiveisDoUsuario(@Param("usuarioId") Long usuarioId);
}