package br.edu.ifg.luziania.reserva_salas.model.service;

import br.edu.ifg.luziania.reserva_salas.model.entity.LogAuditoria;
import br.edu.ifg.luziania.reserva_salas.model.entity.Usuario;
import br.edu.ifg.luziania.reserva_salas.model.repository.LogAuditoriaRepository;
import br.edu.ifg.luziania.reserva_salas.model.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class AuditoriaService {

    @Autowired
    private LogAuditoriaRepository repository;

    @Autowired
    private UsuarioRepository usuarioRepository;

    /**
     * Registra uma ação buscando os dados institucionais do operador através de sua Matrícula
     */
    public void registrarAcao(String acao, String matriculaUsuario) {
        // Busca o usuário de forma performática pela coluna indexada de matrícula
        Usuario usuario = usuarioRepository.findByMatricula(matriculaUsuario)
                .orElse(null); // Retorna null se for uma ação do sistema ou se não localizar

        // Envia o objeto Usuario mapeado para o construtor contextual
        LogAuditoria log = new LogAuditoria(acao, usuario);
        repository.save(log);
    }

    public List<LogAuditoria> listarTodos() {
        return repository.findAllByOrderByIdDesc(); // Ajustado para trazer os mais recentes primeiro
    }
}