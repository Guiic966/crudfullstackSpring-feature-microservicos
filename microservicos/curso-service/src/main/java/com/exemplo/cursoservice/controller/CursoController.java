package com.exemplo.cursoservice.controller;

import com.exemplo.cursoservice.model.Curso;
import com.exemplo.cursoservice.service.CursoService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/cursos")
public class CursoController {

    private final CursoService service;

    public CursoController(CursoService service) {
        this.service = service;
    }


    @GetMapping
    public List<Curso> listarTodos() {
        return service.listarTodos();
    }


    @GetMapping("/ativos")
    public List<Curso> listarAtivos() {
        return service.listarAtivos();
    }


    @GetMapping("/{id}")
    public ResponseEntity<Curso> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(service.buscarPorId(id));
    }


    @GetMapping("/buscar")
    public List<Curso> buscarPorNome(@RequestParam String nome) {
        return service.buscarPorNome(nome);
    }


    @GetMapping("/carga")
    public List<Curso> buscarPorCargaHoraria(@RequestParam int max) {
        return service.buscarPorCargaHoraria(max);
    }


    @PostMapping
    public ResponseEntity<Curso> criar(@RequestBody Curso curso) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.criar(curso));
    }


    @PutMapping("/{id}")
    public ResponseEntity<Curso> atualizar(@PathVariable Long id, @RequestBody Curso dados) {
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