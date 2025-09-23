package com.exemplo.estudantes.repository;

import com.exemplo.estudantes.model.Matricula;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface MatriculaRepository extends JpaRepository<Matricula, Long> {
    
    // Buscar matrículas por número de matrícula do estudante
    List<Matricula> findByNumeroMatricula(String numeroMatricula);

    // Buscar matrículas por código da disciplina
    List<Matricula> findByCodigoDisciplina(String codigoDisciplina);

    // Buscar matrícula específica por estudante, disciplina e horário
    Optional<Matricula> findByNumeroMatriculaAndCodigoDisciplinaAndHorario(
            String numeroMatricula, String codigoDisciplina, String horario);

    // Verificar se já existe matrícula para o mesmo estudante, disciplina e horário
    boolean existsByNumeroMatriculaAndCodigoDisciplinaAndHorario(
            String numeroMatricula, String codigoDisciplina, String horario);
}
