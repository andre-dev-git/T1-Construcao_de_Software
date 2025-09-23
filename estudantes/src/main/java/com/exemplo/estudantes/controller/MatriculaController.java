package com.exemplo.estudantes.controller;

import com.exemplo.estudantes.model.Matricula;
import com.exemplo.estudantes.repository.EstudanteRepository;
import com.exemplo.estudantes.repository.MatriculaRepository;
import com.exemplo.estudantes.service.DisciplinaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/matriculas")
@CrossOrigin(origins = "*")
public class MatriculaController {

    @Autowired
    private MatriculaRepository matriculaRepository;

    @Autowired
    private EstudanteRepository estudanteRepository;

    @Autowired
    private DisciplinaService disciplinaService;

    // GET - Listar todas as matrículas
    @GetMapping
    public ResponseEntity<List<Matricula>> getAllMatriculas() {
        List<Matricula> matriculas = matriculaRepository.findAll();
        return ResponseEntity.ok(matriculas);
    }

    // GET - Buscar matrícula por ID
    @GetMapping("/{id}")
    public ResponseEntity<Matricula> getMatriculaById(@PathVariable Long id) {
        Optional<Matricula> matricula = matriculaRepository.findById(id);
        if (matricula.isPresent()) {
            return ResponseEntity.ok(matricula.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // GET - Buscar matrículas por número de matrícula do estudante
    @GetMapping("/estudante/{numeroMatricula}")
    public ResponseEntity<List<Matricula>> getMatriculasByEstudante(@PathVariable String numeroMatricula) {
        List<Matricula> matriculas = matriculaRepository.findByNumeroMatricula(numeroMatricula);
        if (!matriculas.isEmpty()) {
            return ResponseEntity.ok(matriculas);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // GET - Buscar matrículas por código da disciplina
    @GetMapping("/disciplina/{codigoDisciplina}")
    public ResponseEntity<List<Matricula>> getMatriculasByDisciplina(@PathVariable String codigoDisciplina) {
        List<Matricula> matriculas = matriculaRepository.findByCodigoDisciplina(codigoDisciplina);
        if (!matriculas.isEmpty()) {
            return ResponseEntity.ok(matriculas);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // POST - Efetuar matrícula
    @PostMapping
    public ResponseEntity<Matricula> createMatricula(@RequestBody Matricula matricula) {
        // Validar campos obrigatórios
        if (matricula.getNumeroMatricula() == null || matricula.getNumeroMatricula().trim().isEmpty() ||
            matricula.getCodigoDisciplina() == null || matricula.getCodigoDisciplina().trim().isEmpty() ||
            matricula.getHorario() == null || matricula.getHorario().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        // Validar se o estudante existe
        if (!estudanteRepository.existsByNumeroMatricula(matricula.getNumeroMatricula())) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        // Validar se a disciplina existe no serviço de disciplinas
        if (!disciplinaService.disciplinaExiste(matricula.getCodigoDisciplina(), matricula.getHorario())) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).build();
        }

        // Validar se já existe matrícula para o mesmo estudante, disciplina e horário
        if (matriculaRepository.existsByNumeroMatriculaAndCodigoDisciplinaAndHorario(
                matricula.getNumeroMatricula(), matricula.getCodigoDisciplina(), matricula.getHorario())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        // Validar se o horário é válido (A, B, C, D, E, F, G)
        if (!matricula.getHorario().matches("[A-G]")) {
            return ResponseEntity.badRequest().build();
        }

        Matricula novaMatricula = matriculaRepository.save(matricula);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaMatricula);
    }

    // DELETE - Cancelar matrícula por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteMatricula(@PathVariable Long id) {
        if (matriculaRepository.existsById(id)) {
            matriculaRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // GET - Contar total de matrículas
    @GetMapping("/count")
    public ResponseEntity<Long> getMatriculaCount() {
        long count = matriculaRepository.count();
        return ResponseEntity.ok(count);
    }

    // GET - Buscar disciplinas disponíveis para matrícula (comunica com serviço de disciplinas)
    @GetMapping("/disciplinas-disponiveis")
    public ResponseEntity<List<Map<String, Object>>> getDisciplinasDisponiveis() {
        // Este endpoint poderia listar todas as disciplinas disponíveis
        // Por simplicidade, retornamos uma lista vazia
        // Em um cenário real, faria uma chamada para o serviço de disciplinas
        return ResponseEntity.ok(List.of());
    }
}
