package br.edu.ifg.luziania.reserva_salas.controller;


import br.edu.ifg.luziania.reserva_salas.dto.UsuarioDTO;
import br.edu.ifg.luziania.reserva_salas.model.entity.Usuario;
import br.edu.ifg.luziania.reserva_salas.model.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;


import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    /**
     * AUTENTICAÇÃO (Login)
     * Recebe e-mail e senha via DTO e retorna os dados do usuário se estiver ok.
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody UsuarioDTO loginDTO) {
        try {
            Usuario usuario = usuarioService.autenticar(loginDTO.getEmail(), loginDTO.getSenha());

            // Limpamos a senha antes de enviar para o navegador por segurança
            usuario.setSenha(null);
            return ResponseEntity.ok(usuario);
        } catch (Exception e) {
            // Retorna 401 (Não autorizado) com a mensagem de erro do BO
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

    /**
     * CADASTRO DE USUÁRIOS
     * Usado para criar novos Alunos ou Admins.
     */
    @PostMapping("/cadastrar")
    public ResponseEntity<?> cadastrar(@RequestBody UsuarioDTO dto) {
        try {
            Usuario usuario = new Usuario();
            usuario.setNome(dto.getNome());
            usuario.setEmail(dto.getEmail());
            usuario.setSenha(dto.getSenha());
            usuario.setPerfil(dto.getPerfil());

            Usuario salvo = usuarioService.salvar(usuario);
            salvo.setSenha(null);
            return ResponseEntity.status(HttpStatus.CREATED).body(salvo);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body("Erro ao cadastrar: " + e.getMessage());
        }
    }

    /**
     * LISTAGEM GERAL
     * Útil para o Admin visualizar todos os usuários do sistema.
     */
    @GetMapping
    public List<Usuario> listar() {
        List<Usuario> lista = usuarioService.listarTodos();
        // Oculta senhas na listagem
        lista.forEach(u -> u.setSenha(null));
        return lista;
    }
}