package com.exemplo.estudantes.controller;

import com.exemplo.estudantes.model.Estudante;
import com.exemplo.estudantes.repository.EstudanteRepository;
import com.exemplo.estudantes.service.DisciplinaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("/api/estudantes")
@CrossOrigin(origins = "*")
public class EstudanteController {

    @Autowired
    private EstudanteRepository estudanteRepository;

    @Autowired
    private DisciplinaService disciplinaService;

    // GET - Listar todos os estudantes
    @GetMapping
    public ResponseEntity<List<Estudante>> getAllEstudantes() {
        List<Estudante> estudantes = estudanteRepository.findAll();
        return ResponseEntity.ok(estudantes);
    }

    // GET - Buscar estudante por ID
    @GetMapping("/{id}")
    public ResponseEntity<Estudante> getEstudanteById(@PathVariable Long id) {
        Optional<Estudante> estudante = estudanteRepository.findById(id);
        if (estudante.isPresent()) {
            return ResponseEntity.ok(estudante.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // GET - Buscar estudante por número de matrícula
    @GetMapping("/matricula/{numeroMatricula}")
    public ResponseEntity<Estudante> getEstudanteByNumeroMatricula(@PathVariable String numeroMatricula) {
        Optional<Estudante> estudante = estudanteRepository.findByNumeroMatricula(numeroMatricula);
        if (estudante.isPresent()) {
            return ResponseEntity.ok(estudante.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // GET - Buscar estudantes por nome (pode retornar múltiplos)
    @GetMapping("/nome/{nome}")
    public ResponseEntity<List<Estudante>> getEstudantesByNome(@PathVariable String nome) {
        List<Estudante> estudantes = estudanteRepository.findByNomeContainingIgnoreCase(nome);
        if (!estudantes.isEmpty()) {
            return ResponseEntity.ok(estudantes);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // POST - Cadastrar novo estudante
    @PostMapping
    public ResponseEntity<Estudante> createEstudante(@RequestBody Estudante estudante) {
        // Validar se o número de matrícula já existe
        if (estudante.getNumeroMatricula() != null && 
            estudanteRepository.existsByNumeroMatricula(estudante.getNumeroMatricula())) {
            return ResponseEntity.status(HttpStatus.CONFLICT).build();
        }

        // Validar campos obrigatórios
        if (estudante.getNome() == null || estudante.getNome().trim().isEmpty() ||
            estudante.getNumeroMatricula() == null || estudante.getNumeroMatricula().trim().isEmpty()) {
            return ResponseEntity.badRequest().build();
        }

        Estudante novoEstudante = estudanteRepository.save(estudante);
        return ResponseEntity.status(HttpStatus.CREATED).body(novoEstudante);
    }

    // DELETE - Deletar estudante por ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEstudante(@PathVariable Long id) {
        if (estudanteRepository.existsById(id)) {
            estudanteRepository.deleteById(id);
            return ResponseEntity.noContent().build();
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // GET - Contar total de estudantes
    @GetMapping("/count")
    public ResponseEntity<Long> getEstudanteCount() {
        long count = estudanteRepository.count();
        return ResponseEntity.ok(count);
    }

    // ========== ENDPOINTS PARA CONSULTA DE DISCIPLINAS ==========
    
    // GET - Listar todas as disciplinas
    @GetMapping("/disciplinas")
    @SuppressWarnings("unchecked")
    public ResponseEntity<List<Map<String, Object>>> getAllDisciplinas() {
        try {
            // Fazer requisição para o serviço de disciplinas
            String url = "http://disciplinas-service:8080/api/disciplinas";
            List<Map<String, Object>> disciplinas = disciplinaService.restTemplate.getForObject(url, List.class);
            return ResponseEntity.ok(disciplinas);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        }
    }

    // GET - Buscar disciplina por ID
    @GetMapping("/disciplinas/{id}")
    @SuppressWarnings("unchecked")
    public ResponseEntity<Map<String, Object>> getDisciplinaById(@PathVariable Long id) {
        try {
            String url = "http://disciplinas-service:8080/api/disciplinas/" + id;
            Map<String, Object> disciplina = disciplinaService.restTemplate.getForObject(url, Map.class);
            if (disciplina != null) {
                return ResponseEntity.ok(disciplina);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        }
    }

    // GET - Buscar disciplinas por código
    @GetMapping("/disciplinas/codigo/{codigo}")
    public ResponseEntity<List<Map<String, Object>>> getDisciplinasByCodigo(@PathVariable String codigo) {
        List<Map<String, Object>> disciplinas = disciplinaService.buscarDisciplinasPorCodigo(codigo);
        if (disciplinas != null && !disciplinas.isEmpty()) {
            return ResponseEntity.ok(disciplinas);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // GET - Buscar disciplina por código e horário específico
    @GetMapping("/disciplinas/codigo/{codigo}/horario/{horario}")
    public ResponseEntity<Map<String, Object>> getDisciplinaByCodigoAndHorario(@PathVariable String codigo, @PathVariable String horario) {
        Map<String, Object> disciplina = disciplinaService.buscarDisciplina(codigo, horario);
        if (disciplina != null) {
            return ResponseEntity.ok(disciplina);
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    // GET - Buscar disciplinas por nome
    @GetMapping("/disciplinas/nome/{nome}")
    @SuppressWarnings("unchecked")
    public ResponseEntity<List<Map<String, Object>>> getDisciplinasByNome(@PathVariable String nome) {
        try {
            String url = "http://disciplinas-service:8080/api/disciplinas/nome/" + nome;
            List<Map<String, Object>> disciplinas = disciplinaService.restTemplate.getForObject(url, List.class);
            if (disciplinas != null && !disciplinas.isEmpty()) {
                return ResponseEntity.ok(disciplinas);
            } else {
                return ResponseEntity.notFound().build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        }
    }

    // GET - Contar total de disciplinas
    @GetMapping("/disciplinas/count")
    public ResponseEntity<Long> getDisciplinaCount() {
        try {
            String url = "http://disciplinas-service:8080/api/disciplinas/count";
            Long count = disciplinaService.restTemplate.getForObject(url, Long.class);
            return ResponseEntity.ok(count);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.SERVICE_UNAVAILABLE).build();
        }
    }
}
