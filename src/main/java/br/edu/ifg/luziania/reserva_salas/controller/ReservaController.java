package br.edu.ifg.luziania.reserva_salas.controller;

import br.edu.ifg.luziania.reserva_salas.model.entity.*;
import br.edu.ifg.luziania.reserva_salas.model.repository.*;
import br.edu.ifg.luziania.reserva_salas.model.service.ReservaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;

@RestController
@RequestMapping("/api/reservas")
public class ReservaController {

    @Autowired private ReservaService reservaService;
    @Autowired private ReservaRepository reservaRepository;
    @Autowired private UsuarioRepository usuarioRepository;
    @Autowired private ConviteRepository conviteRepository;

    @PostMapping("/solicitar")
    public ResponseEntity<?> solicitar(@RequestBody Map<String, Object> payload) {
        try {
            Reserva r = new Reserva();
            r.setData(LocalDate.parse(payload.get("data").toString()));
            r.setTurno(payload.get("turno").toString());

            Long uId = Long.parseLong(payload.get("usuarioId").toString());
            r.setUsuario(usuarioRepository.findById(uId).orElseThrow());

            Long sId = Long.parseLong(payload.get("salaId").toString());
            Sala s = new Sala(); s.setId(sId);
            r.setSala(s);

            List<?> convRaw = (List<?>) payload.get("convidados");
            List<Long> convIds = new ArrayList<>();
            if (convRaw != null) {
                for (Object item : convRaw) convIds.add(Long.parseLong(item.toString()));
            }

            return ResponseEntity.ok(reservaService.solicitarReserva(r, convIds));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/pendencias")
    public List<Reserva> listarPendencias() {
        return reservaRepository.findAll().stream()
                .filter(r -> "PENDENTE".equals(r.getStatus()))
                .toList();
    }

    // 👉 ALTERAÇÃO AQUI: Método reestruturado para mapear explicitamente os atributos e forçar o envio do perfil
    @GetMapping("/usuarios-convidaveis")
    public List<Map<String, Object>> listarConvidaveis(@RequestParam Object meuId) {
        try {
            Long idLogado = Long.parseLong(meuId.toString());
            List<Usuario> todos = usuarioRepository.findAll();

            return todos.stream()
                    .filter(u -> !u.getId().equals(idLogado) && !"ADMIN".equals(u.getPerfil()) && !"ADMINISTRATIVO".equals(u.getPerfil()))
                    .map(u -> {
                        Map<String, Object> dto = new HashMap<>();
                        dto.put("id", u.getId());
                        dto.put("nome", u.getNome());
                        dto.put("perfil", u.getPerfil());
                        return dto;
                    })
                    .toList();
        } catch (Exception e) {
            return new ArrayList<>();
        }
    }

    @GetMapping("/minhas-com-convidados")
    public List<Map<String, Object>> listarMinhasComConvidados(@RequestParam Long usuarioId) {
        Usuario anfitriao = usuarioRepository.findById(usuarioId).orElseThrow();
        List<Reserva> minhas = reservaRepository.findByUsuario(anfitriao);
        return minhas.stream().map(r -> {
            Map<String, Object> map = new HashMap<>();
            map.put("salaNome", r.getSala().getNome());
            map.put("data", r.getData().toString());
            map.put("turno", r.getTurno());
            map.put("statusAdmin", r.getStatus());
            List<Convite> convites = conviteRepository.findByReserva(r);
            map.put("convidados", convites.stream().map(c -> {
                Map<String, Object> cMap = new HashMap<>();
                cMap.put("nome", c.getConvidado().getNome());
                cMap.put("perfil", c.getConvidado().getPerfil());
                cMap.put("status", c.getStatus());
                return cMap;
            }).toList());
            return map;
        }).toList();
    }

    @GetMapping("/meus-convites-por-status")
    public List<Convite> listarConvites(@RequestParam Long usuarioId, @RequestParam String status) {
        Usuario u = usuarioRepository.findById(usuarioId).orElseThrow();
        return conviteRepository.findByConvidadoAndStatus(u, status.toUpperCase());
    }

    @GetMapping("/ocupacao/{salaId}")
    public List<Reserva> buscarOcupacao(@PathVariable Long salaId, @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate data) {
        Sala s = new Sala(); s.setId(salaId);
        return reservaRepository.findBySalaAndData(s, data);
    }

    @GetMapping("/cronograma")
    public List<Reserva> cronograma(@RequestParam Long usuarioId) {
        Usuario u = usuarioRepository.findById(usuarioId)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado."));

        if ("ADMIN".equals(u.getPerfil()) || ("ADMINISTRATIVO".equals(u.getPerfil()) && u.isTemAcessoAdmin())) {
            return reservaRepository.findAllByOrderByDataAscTurnoAsc();
        }

        return reservaRepository.buscarReservasVisiveisDoUsuario(u.getId());
    }

    @PutMapping("/convite/{id}/responder")
    public ResponseEntity<?> responder(@PathVariable Long id, @RequestParam String acao, @RequestParam(required = false) String motivo) {
        try {
            reservaService.responderConvite(id, acao, motivo);
            return ResponseEntity.ok().build();
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/aprovar/{id}")
    public ResponseEntity<?> aprovar(@PathVariable Long id, @RequestParam String matriculaAdmin) {
        try {
            return ResponseEntity.ok(reservaService.aprovarReserva(id, matriculaAdmin));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PutMapping("/recusar/{id}")
    public ResponseEntity<?> recusar(@PathVariable Long id, @RequestParam String motivo, @RequestParam String matriculaAdmin) {
        try {
            return ResponseEntity.ok(reservaService.recusarReserva(id, motivo, matriculaAdmin));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}