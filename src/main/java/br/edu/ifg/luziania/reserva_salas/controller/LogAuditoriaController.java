package br.edu.ifg.luziania.reserva_salas.controller;

import br.edu.ifg.luziania.reserva_salas.model.entity.LogAuditoria;
import br.edu.ifg.luziania.reserva_salas.model.repository.LogAuditoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.List;

@RestController
@RequestMapping("/api/logs")
public class LogAuditoriaController {

    @Autowired
    private LogAuditoriaRepository logAuditoriaRepository;

    @GetMapping
    public List<LogAuditoria> listarLogs() {
        return logAuditoriaRepository.findAllByOrderByIdDesc();
    }
}