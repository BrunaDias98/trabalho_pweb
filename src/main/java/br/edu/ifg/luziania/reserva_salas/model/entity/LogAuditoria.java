package br.edu.ifg.luziania.reserva_salas.model.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class LogAuditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String acao;
    private String usuarioEmail;
    private LocalDateTime dataHora;

    public LogAuditoria() {}

    public LogAuditoria(String acao, String usuarioEmail) {
        this.acao = acao;
        this.usuarioEmail = usuarioEmail;
        this.dataHora = LocalDateTime.now();
    }

    // Getters
    public Long getId() { return id; }
    public String getAcao() { return acao; }
    public String getUsuarioEmail() { return usuarioEmail; }
    public LocalDateTime getDataHora() { return dataHora; }
}