package com.exemplo.disciplinas.model;

import jakarta.persistence.*;

@Entity
@Table(name = "disciplinas")
public class Disciplina {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "codigo", nullable = false, length = 20)
    private String codigo;
    
    @Column(name = "nome", nullable = false, length = 100)
    private String nome;
    
    @Column(name = "horario", nullable = false, length = 1)
    private String horario; // A, B, C, D, E, F, G

    // Construtor padrão
    public Disciplina() {}

    // Construtor com parâmetros
    public Disciplina(Long id, String codigo, String nome, String horario) {
        this.id = id;
        this.codigo = codigo;
        this.nome = nome;
        this.horario = horario;
    }

    // Getters e Setters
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

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    @Override
    public String toString() {
        return "Disciplina{" +
                "id=" + id +
                ", codigo='" + codigo + '\'' +
                ", nome='" + nome + '\'' +
                ", horario='" + horario + '\'' +
                '}';
    }
}
