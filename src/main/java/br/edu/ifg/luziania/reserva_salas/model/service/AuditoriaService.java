package br.edu.ifg.luziania.reserva_salas.model.service;


import br.edu.ifg.luziania.reserva_salas.model.entity.LogAuditoria;
import br.edu.ifg.luziania.reserva_salas.model.repository.LogAuditoriaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AuditoriaService {

    @Autowired
    private LogAuditoriaRepository repository;

    // Método simples que será chamado por outros BOs
    public void registrarAcao(String acao, String emailUsuario) {
        LogAuditoria log = new LogAuditoria(acao, emailUsuario);
        repository.save(log);
    }

    public List<LogAuditoria> listarTodos() {
        return repository.findAll();
    }
}