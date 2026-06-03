package com.exemplo.turmaservice.controller;

import com.exemplo.turmaservice.model.Turma;
import com.exemplo.turmaservice.service.TurmaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/turmas")
public class TurmaController {

    private final TurmaService service;

    public TurmaController(TurmaService service) {
        this.service = service;
    }


    @GetMapping
    public List<Turma> listarTodos() {
        return service.listarTodos();
    }


    @GetMapping("/ativos")
    public List<Turma> listarAtivos() {
        return service.listarAtivos();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Turma> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/disciplina/{disciplinaId}")
    public List<Turma> buscarPorDisciplina(@PathVariable Long disciplinaId) {
        return service.buscarPorDisciplina(disciplinaId);
    }


    @GetMapping("/professor/{professorId}")
    public List<Turma> buscarPorProfessor(@PathVariable Long professorId) {
        return service.buscarPorProfessor(professorId);
    }


    @GetMapping("/semestre/{semestre}")
    public List<Turma> buscarPorSemestre(@PathVariable String semestre) {
        return service.buscarPorSemestre(semestre);
    }


    @PostMapping
    public ResponseEntity<Turma> criar(@RequestBody Turma turma) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(turma));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Turma> atualizar(@PathVariable Long id, @RequestBody Turma dados) {
        return ResponseEntity.ok(service.atualizar(id, dados));
    }

 
    @PatchMapping("/{id}/desativar")
    public ResponseEntity<Void> desativar(@PathVariable Long id) {
        service.desativar(id);
        return ResponseEntity.noContent().build();
    }


    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletar(@PathVariable Long id) {
        service.deletar(id);
        return ResponseEntity.noContent().build();
    }
}