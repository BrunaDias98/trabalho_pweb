package br.edu.ifg.luziania.reserva_salas.model.repository;

import br.edu.ifg.luziania.reserva_salas.model.entity.Convite;
import br.edu.ifg.luziania.reserva_salas.model.entity.Reserva;
import br.edu.ifg.luziania.reserva_salas.model.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ConviteRepository extends JpaRepository<Convite, Long> {
    List<Convite> findByConvidadoAndStatus(Usuario convidado, String status);

    // Essencial para o anfitrião ver quem aceitou/recusou
    List<Convite> findByReserva(Reserva reserva);
}