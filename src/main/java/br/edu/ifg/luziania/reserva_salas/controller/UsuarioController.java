package br.edu.ifg.luziania.reserva_salas.controller;

import br.edu.ifg.luziania.reserva_salas.model.entity.Usuario;
import br.edu.ifg.luziania.reserva_salas.model.service.UsuarioService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    private UsuarioService usuarioService;

    /**
     * Endpoint de Login adaptado para ler a matrícula enviada pela propriedade "email" do formulário antigo
     */
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> loginDTO) {
        try {
            // Mapeia o campo do input antigo (que coletará o texto digitado, ex: '10002') para a lógica de matrícula
            String matriculaInformada = loginDTO.get("email");
            String senhaInformada = loginDTO.get("senha");

            Usuario usuario = usuarioService.autenticar(matriculaInformada, senhaInformada);

            // Oculta a senha antes de trafegar na rede por conformidade com segurança de dados
            usuario.setSenha(null);
            return ResponseEntity.ok(usuario);
        } catch (Exception e) {
            // Devolve o código 401 com a mensagem exata disparada pela Regra de Negócio
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(e.getMessage());
        }
    }

    /**
     * Endpoint para listagem de usuários do sistema central (Ocultando senhas)
     */
    @GetMapping
    public List<Usuario> listar() {
        List<Usuario> lista = usuarioService.listarTodos();
        lista.forEach(u -> u.setSenha(null));
        return lista;
    }

    /**
     * Endpoint que o Super Admin utilizará no painel para ativar privilégios de outros administrativos
     */
    @PutMapping("/conceder-acesso/{id}")
    public ResponseEntity<?> concederAcesso(@PathVariable Long id) {
        try {
            Usuario atualizado = usuarioService.concederAcessoAdmin(id);
            atualizado.setSenha(null);
            return ResponseEntity.ok(atualizado);
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}