package com.exemplo.estudantes.repository;

import com.exemplo.estudantes.model.Estudante;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface EstudanteRepository extends JpaRepository<Estudante, Long> {
    
    // Buscar estudante por número de matrícula
    Optional<Estudante> findByNumeroMatricula(String numeroMatricula);

    // Buscar estudantes por nome (pode retornar múltiplos)
    List<Estudante> findByNomeContainingIgnoreCase(String nome);

    // Verificar se número de matrícula já existe
    boolean existsByNumeroMatricula(String numeroMatricula);
}
