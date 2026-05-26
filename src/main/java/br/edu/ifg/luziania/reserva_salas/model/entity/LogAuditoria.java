package br.edu.ifg.luziania.reserva_salas.model.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "log_auditoria")
public class LogAuditoria {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String acao;
    private String usuarioEmail;
    private String usuarioMatricula;
    private String usuarioNome;
    private String usuarioSetor;
    private LocalDateTime dataHora;

    public LogAuditoria() {}

    // Construtor completo e inteligente que extrai os metadados diretamente da nossa entidade Usuario
    public LogAuditoria(String acao, Usuario usuario) {
        this.acao = acao;
        if (usuario != null) {
            this.usuarioEmail = usuario.getEmail();
            this.usuarioMatricula = usuario.getMatricula();
            this.usuarioNome = usuario.getNome();
            this.usuarioSetor = usuario.getSetor();
        } else {
            this.usuarioMatricula = "SISTEMA";
            this.usuarioNome = "Rotina Automática";
        }
        this.dataHora = LocalDateTime.now();
    }

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getAcao() { return acao; }
    public void setAcao(String acao) { this.acao = acao; }

    public String getUsuarioEmail() { return usuarioEmail; }
    public void setUsuarioEmail(String usuarioEmail) { this.usuarioEmail = usuarioEmail; }

    public String getUsuarioMatricula() { return usuarioMatricula; }
    public void setUsuarioMatricula(String usuarioMatricula) { this.usuarioMatricula = usuarioMatricula; }

    public String getUsuarioNome() { return usuarioNome; }
    public void setUsuarioNome(String usuarioNome) { this.usuarioNome = usuarioNome; }

    public String getUsuarioSetor() { return usuarioSetor; }
    public void setUsuarioSetor(String usuarioSetor) { this.usuarioSetor = usuarioSetor; }

    public LocalDateTime getDataHora() { return dataHora; }
    public void setDataHora(LocalDateTime dataHora) { this.dataHora = dataHora; }
}