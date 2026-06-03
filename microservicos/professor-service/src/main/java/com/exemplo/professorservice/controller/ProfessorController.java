package com.exemplo.professorservice.controller;

import com.exemplo.professorservice.model.Professor;
import com.exemplo.professorservice.service.ProfessorService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/professores")
public class ProfessorController {


    private final ProfessorService service;

    public ProfessorController(ProfessorService service) {
        this.service = service;
    }

    @GetMapping
    public List<Professor> listarTodos() {
        return service.listarTodos();
    }


    @GetMapping("/ativos")
    public List<Professor> listarAtivos() {
        return service.listarAtivos();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Professor> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }

    @GetMapping("/disciplina/{disciplinaId}")
    public List<Professor> buscarPorDisciplina(@PathVariable Long disciplinaId) {
        return service.buscarPorDisciplina(disciplinaId);
    }


    @GetMapping("/especialidade/{especialidade}")
    public List<Professor> buscarPorEspecialidade(@PathVariable String especialidade) {
        return service.buscarPorEspecialidade(especialidade);
    }


    @PostMapping
    public ResponseEntity<Professor> criar(@RequestBody Professor professor) {
        Professor criado = service.criar(professor);
        return ResponseEntity.status(HttpStatus.CREATED).body(criado);
    }

    @PutMapping("/{id}")
    public ResponseEntity<Professor> atualizar(@PathVariable Long id, @RequestBody Professor dados) {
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