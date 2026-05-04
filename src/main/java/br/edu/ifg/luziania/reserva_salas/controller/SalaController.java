package br.edu.ifg.luziania.reserva_salas.controller;

import br.edu.ifg.luziania.reserva_salas.model.entity.Sala;
import br.edu.ifg.luziania.reserva_salas.model.repository.SalaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.Arrays;
import java.util.List;

@RestController
@RequestMapping("/api/salas")
public class SalaController {

    @Autowired
    private SalaRepository salaRepository;

    @PostMapping("/cadastrar")
    public Sala cadastrar(@RequestBody Sala sala) {
        return salaRepository.save(sala);
    }

    @GetMapping("/disponiveis")
    public List<Sala> listarPorPerfil(@RequestParam String perfil) {
        if (perfil.equals("ADMIN")) {
            return salaRepository.findAll();
        }
        // Retorna salas específicas do perfil + salas marcadas como "AMBOS"
        return salaRepository.findByDestinadoAIn(Arrays.asList(perfil, "AMBOS"));
    }
}