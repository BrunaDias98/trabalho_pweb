package br.edu.ifg.luziania.reserva_salas.model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(unique = true) // Garante que não existam dois e-mails iguais
    private String email;

    private String senha;

    private String perfil; // "ALUNO" ou "ADMIN"

    // Construtor vazio (Obrigatório para o Banco de Dados)
    public Usuario() {}

    // Getters e Setters (Essenciais para o sistema funcionar)
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getSenha() { return senha; }
    public void setSenha(String senha) { this.senha = senha; }
    public String getPerfil() { return perfil; }
    public void setPerfil(String perfil) { this.perfil = perfil; }
}