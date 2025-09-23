package com.exemplo.disciplinas.repository;

import com.exemplo.disciplinas.model.Disciplina;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {
    
    // Buscar disciplinas por código (pode retornar múltiplas se tiver horários diferentes)
    List<Disciplina> findByCodigo(String codigo);

    // Buscar disciplina por código e horário específico
    Optional<Disciplina> findByCodigoAndHorario(String codigo, String horario);

    // Buscar disciplinas por nome (pode retornar múltiplas)
    List<Disciplina> findByNomeContainingIgnoreCase(String nome);
}
