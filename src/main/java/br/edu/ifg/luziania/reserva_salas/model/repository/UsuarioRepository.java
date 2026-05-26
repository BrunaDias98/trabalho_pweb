package br.edu.ifg.luziania.reserva_salas.model.repository;

import br.edu.ifg.luziania.reserva_salas.model.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<Usuario, Long> {

    // Método crucial para buscar o usuário através da matrícula vinda do import.sql
    Optional<Usuario> findByMatricula(String matricula);
}