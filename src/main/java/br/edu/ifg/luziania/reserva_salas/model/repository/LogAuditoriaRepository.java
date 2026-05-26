package br.edu.ifg.luziania.reserva_salas.model.repository;

import br.edu.ifg.luziania.reserva_salas.model.entity.LogAuditoria;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;

@Repository
public interface LogAuditoriaRepository extends JpaRepository<LogAuditoria, Long> {
    // Retorna os logs mais recentes primeiro na listagem da Aba do Painel
    List<LogAuditoria> findAllByOrderByIdDesc();
}