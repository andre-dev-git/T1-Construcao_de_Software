package com.exemplo.estudantes.model;

import jakarta.persistence.*;

@Entity
@Table(name = "matriculas")
public class Matricula {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    @Column(name = "numero_matricula", nullable = false, length = 20)
    private String numeroMatricula; // Número de matrícula do estudante
    
    @Column(name = "codigo_disciplina", nullable = false, length = 20)
    private String codigoDisciplina; // Código da disciplina
    
    @Column(name = "horario", nullable = false, length = 1)
    private String horario; // Horário da disciplina (A, B, C, D, E, F, G)

    // Construtor padrão
    public Matricula() {}

    // Construtor com parâmetros
    public Matricula(Long id, String numeroMatricula, String codigoDisciplina, String horario) {
        this.id = id;
        this.numeroMatricula = numeroMatricula;
        this.codigoDisciplina = codigoDisciplina;
        this.horario = horario;
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNumeroMatricula() {
        return numeroMatricula;
    }

    public void setNumeroMatricula(String numeroMatricula) {
        this.numeroMatricula = numeroMatricula;
    }

    public String getCodigoDisciplina() {
        return codigoDisciplina;
    }

    public void setCodigoDisciplina(String codigoDisciplina) {
        this.codigoDisciplina = codigoDisciplina;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    @Override
    public String toString() {
        return "Matricula{" +
                "id=" + id +
                ", numeroMatricula='" + numeroMatricula + '\'' +
                ", codigoDisciplina='" + codigoDisciplina + '\'' +
                ", horario='" + horario + '\'' +
                '}';
    }
}
