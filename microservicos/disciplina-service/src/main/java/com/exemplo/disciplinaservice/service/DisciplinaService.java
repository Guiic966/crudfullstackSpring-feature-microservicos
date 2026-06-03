package com.exemplo.disciplinaservice.service;

import com.exemplo.disciplinaservice.model.Disciplina;
import com.exemplo.disciplinaservice.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class DisciplinaService {

    private final DisciplinaRepository repository;

    public DisciplinaService(DisciplinaRepository repository) {
        this.repository = repository;
    }

    public List<Disciplina> listarTodos() {
        return repository.findAll();
    }

    public List<Disciplina> listarAtivos() {
        return repository.findByAtivo(true);
    }

    public Disciplina buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Disciplina não encontrada: " + id));
    }

    public List<Disciplina> buscarPorCurso(Long cursoId) {
        return repository.findByCursoId(cursoId);
    }

    public List<Disciplina> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    public Disciplina criar(Disciplina disciplina) {
        disciplina.setAtivo(true);
        return repository.save(disciplina);
    }

    public Disciplina atualizar(Long id, Disciplina dados) {
        Disciplina existente = buscarPorId(id);
        existente.setNome(dados.getNome());
        existente.setEmenta(dados.getEmenta());
        existente.setCargaHoraria(dados.getCargaHoraria());
        existente.setCursoId(dados.getCursoId());
        return repository.save(existente);
    }

    public void desativar(Long id) {
        Disciplina disciplina = buscarPorId(id);
        disciplina.setAtivo(false);
        repository.save(disciplina);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        repository.deleteById(id);
    }
}