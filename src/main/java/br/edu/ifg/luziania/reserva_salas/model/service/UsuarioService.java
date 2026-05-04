package br.edu.ifg.luziania.reserva_salas.model.service;


import br.edu.ifg.luziania.reserva_salas.model.entity.Usuario;
import br.edu.ifg.luziania.reserva_salas.model.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    public Usuario salvar(Usuario usuario) {
        // Aqui você poderia colocar validações no futuro
        return usuarioRepository.save(usuario);
    }

    public List<Usuario> listarTodos() {
        return usuarioRepository.findAll();
    }

    public Usuario autenticar(String email, String senha) {
        return usuarioRepository.findByEmail(email)
                .filter(u -> u.getSenha().equals(senha))
                .orElseThrow(() -> new RuntimeException("E-mail ou senha inválidos."));
    }
}