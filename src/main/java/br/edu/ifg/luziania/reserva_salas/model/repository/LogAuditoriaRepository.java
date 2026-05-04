package br.edu.ifg.luziania.reserva_salas.model.repository;


import br.edu.ifg.luziania.reserva_salas.model.entity.LogAuditoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LogAuditoriaRepository extends JpaRepository<LogAuditoria, Long> {
}