package br.edu.ifg.luziania.reserva_salas.model.entity;


import jakarta.persistence.*;

@Entity
@Table(name = "salas")
public class Sala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nome;
    private Integer capacidade;
    private String localizacao;
    private String andar;      // Novo campo solicitado
    private String destinadoA; // ALUNO, PROFESSOR ou AMBOS

    public Sala() {}

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }

    public Integer getCapacidade() { return capacidade; }
    public void setCapacidade(Integer capacidade) { this.capacidade = capacidade; }

    public String getLocalizacao() { return localizacao; }
    public void setLocalizacao(String localizacao) { this.localizacao = localizacao; }

    public String getAndar() { return andar; }
    public void setAndar(String andar) { this.andar = andar; }

    public String getDestinadoA() { return destinadoA; }
    public void setDestinadoA(String destinadoA) { this.destinadoA = destinadoA; }
}