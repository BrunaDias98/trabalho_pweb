package br.edu.ifg.luziania.reserva_salas.model.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "usuarios")
public class Usuario {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;

    @Column(unique = true)
    private String email;

    private String senha;

    private String perfil; // "ALUNO", "PROFESSOR" ou "ADMINISTRATIVO"

    @Column(unique = true)
    private String matricula;

    private String setor;

    private boolean temAcessoAdmin;

    // Construtor padrão obrigatório para o JPA/Hibernate
    public Usuario() {}

    // Getters e Setters Completos
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public String getPerfil() {
        return perfil;
    }

    public void setPerfil(String perfil) {
        this.perfil = perfil;
    }

    public String getMatricula() {
        return matricula;
    }

    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }

    public String getSetor() {
        return setor;
    }

    public void setSetor(String setor) {
        this.setor = setor;
    }

    public boolean isTemAcessoAdmin() {
        return temAcessoAdmin;
    }

    public void setTemAcessoAdmin(boolean temAcessoAdmin) {
        this.temAcessoAdmin = temAcessoAdmin;
    }
}