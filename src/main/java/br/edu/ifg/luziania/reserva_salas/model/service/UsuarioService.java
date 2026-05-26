package br.edu.ifg.luziania.reserva_salas.model.service;

import br.edu.ifg.luziania.reserva_salas.model.entity.Usuario;
import br.edu.ifg.luziania.reserva_salas.model.entity.LogAuditoria;
import br.edu.ifg.luziania.reserva_salas.model.repository.UsuarioRepository;
import br.edu.ifg.luziania.reserva_salas.model.repository.LogAuditoriaRepository;
import org.mindrot.jbcrypt.BCrypt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private LogAuditoriaRepository logAuditoriaRepository;

    /**
     * Valida as credenciais institucionais utilizando verificação criptográfica BCrypt.
     */
    public Usuario autenticar(String matricula, String senha) {
        // Localiza o usuário pela chave única de matrícula
        Usuario usuario = usuarioRepository.findByMatricula(matricula)
                .orElseThrow(() -> new RuntimeException("Matrícula não cadastrada no sistema institucional."));

        // 👉 REGRA DE SEGURANÇA: Compara o texto puro digitado com o Hash seguro do banco
        if (!BCrypt.checkpw(senha, usuario.getSenha())) {
            throw new RuntimeException("Senha incorreta.");
        }

        // Validação de barreira para colaboradores técnicos com acesso bloqueado pela coordenação
        if ("ADMINISTRATIVO".equals(usuario.getPerfil()) && !usuario.isTemAcessoAdmin()) {
            throw new RuntimeException("Usuário não autorizado. Solicite liberação de perfil à Coordenação.");
        }

        // GRAVAÇÃO DE AUDITORIA: Registra o sucesso da autenticação
        logAuditoriaRepository.save(new LogAuditoria("AUTENTICAÇÃO: Efetuou login com sucesso no painel", usuario));

        return usuario;
    }

    /**
     * Retorna a listagem global de usuários cadastrados no banco.
     */
    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    /**
     * Eleva os privilégios de um Agente Administrativo para o perfil Admin.
     */
    public Usuario concederAcessoAdmin(Long id) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado."));

        if ("ADMINISTRATIVO".equals(usuario.getPerfil())) {
            usuario.setTemAcessoAdmin(true);
            usuario.setPerfil("ADMIN");
            Usuario salvo = usuarioRepository.save(usuario);

            // GRAVAÇÃO DE AUDITORIA: Registra a mudança de privilégios de controle de acesso
            logAuditoriaRepository.save(new LogAuditoria("PRIVILÉGIO: Concedeu acesso de administrador para a matrícula " + salvo.getMatricula(), salvo));

            return salvo;
        }

        throw new RuntimeException("Apenas colaboradores do perfil ADMINISTRATIVO podem receber privilégios de Admin.");
    }
}