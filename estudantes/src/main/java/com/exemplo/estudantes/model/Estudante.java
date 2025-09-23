package com.exemplo.estudantes.model;

import jakarta.persistence.*;

@Entity
@Table(name = "estudantes")
public class Estudante {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "nome", nullable = false, length = 100)
    private String nome;
    
    @Column(name = "numero_matricula", nullable = false, unique = true, length = 20)
    private String numeroMatricula;

    // Construtor padrão
    public Estudante() {}

    // Construtor com parâmetros
    public Estudante(Long id, String nome, String numeroMatricula) {
        this.id = id;
        this.nome = nome;
        this.numeroMatricula = numeroMatricula;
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

    public String getNumeroMatricula() {
        return numeroMatricula;
    }

    public void setNumeroMatricula(String numeroMatricula) {
        this.numeroMatricula = numeroMatricula;
    }

    @Override
    public String toString() {
        return "Estudante{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", numeroMatricula='" + numeroMatricula + '\'' +
                '}';
    }
}
