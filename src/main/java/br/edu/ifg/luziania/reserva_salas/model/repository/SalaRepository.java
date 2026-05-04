package br.edu.ifg.luziania.reserva_salas.model.repository;


import br.edu.ifg.luziania.reserva_salas.model.entity.Sala;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface SalaRepository extends JpaRepository<Sala, Long> {
    // Busca salas que atendam aos perfis passados na lista (ex: ["ALUNO", "AMBOS"])
    List<Sala> findByDestinadoAIn(List<String> perfis);
}