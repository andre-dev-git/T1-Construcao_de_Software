package com.exemplo.disciplinas.controller;

import com.exemplo.disciplinas.model.Disciplina;
import com.exemplo.disciplinas.repository.DisciplinaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/disciplinas")
@CrossOrigin(origins = "*")
public class DisciplinaController {

    @Autowired
    private DisciplinaRepository disciplinaRepository;

    // GET - Listar todas as disciplinas
    @GetMapping
    public ResponseEntity<List<Disciplina>> getAllDisciplinas() {
        List<Disciplina> disciplinas = disciplinaRepository.findAll();
        return ResponseEntity.ok(disciplinas);
    }

    // GET - Buscar disciplina por ID
    @GetMapping("/{id}")
    public ResponseEntity<Disciplina> getDisciplinaById(@PathVariable Long id) {
        Optional<Disciplina> disciplina = disciplinaRepository.findById(id);
        if (disciplina.isPresent()) {
            return ResponseEntity.ok(disciplina.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // GET - Buscar disciplinas por código (pode retornar múltiplas se tiver horários diferentes)
    @GetMapping("/codigo/{codigo}")
    public ResponseEntity<List<Disciplina>> getDisciplinasByCodigo(@PathVariable String codigo) {
        List<Disciplina> disciplinas = disciplinaRepository.findByCodigo(codigo);
        if (!disciplinas.isEmpty()) {
            return ResponseEntity.ok(disciplinas);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // GET - Buscar disciplina por código e horário específico
    @GetMapping("/codigo/{codigo}/horario/{horario}")
    public ResponseEntity<Disciplina> getDisciplinaByCodigoAndHorario(@PathVariable String codigo, @PathVariable String horario) {
        Optional<Disciplina> disciplina = disciplinaRepository.findByCodigoAndHorario(codigo, horario);
        if (disciplina.isPresent()) {
            return ResponseEntity.ok(disciplina.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // GET - Buscar disciplinas por nome (pode retornar múltiplas)
    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<Disciplina>> getDisciplinasByNome(@PathVariable String nome) {
        List<Disciplina> disciplinas = disciplinaRepository.findByNomeContainingIgnoreCase(nome);
        if (!disciplinas.isEmpty()) {
            return ResponseEntity.ok(disciplinas);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // POST - Criar nova disciplina
    @PostMapping
    public ResponseEntity<Disciplina> createDisciplina(@RequestBody Disciplina disciplina) {
        // Validar se a combinação código + horário já existe
        if (disciplina.getCodigo() != null && disciplina.getHorario() != null && 
            disciplinaRepository.findByCodigoAndHorario(disciplina.getCodigo(), disciplina.getHorario()).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        // Validar campos obrigatórios
        if (disciplina.getNome() == null || disciplina.getNome().trim().isEmpty() ||
            disciplina.getCodigo() == null || disciplina.getCodigo().trim().isEmpty() ||
            disciplina.getHorario() == null || disciplina.getHorario().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        // Validar se o horário é válido (A, B, C, D, E, F, G)
        if (!disciplina.getHorario().matches("[A-G]")) {
            return ResponseEntity.badRequest().build();
        }

        Disciplina novaDisciplina = disciplinaRepository.save(disciplina);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaDisciplina);
    }

    // DELETE - Deletar disciplina por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteDisciplina(@PathVariable Long id) {
        if (disciplinaRepository.existsById(id)) {
            disciplinaRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // GET - Contar total de disciplinas
    @GetMapping("/count")
    public ResponseEntity<Long> getDisciplinaCount() {
        long count = disciplinaRepository.count();
        return ResponseEntity.ok(count);
    }
}
