package com.exemplo.turmaservice.service;

import com.exemplo.turmaservice.model.Turma;
import com.exemplo.turmaservice.repository.TurmaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class TurmaService {

    private final TurmaRepository repository;

    public TurmaService(TurmaRepository repository) {
        this.repository = repository;
    }

    public List<Turma> listarTodos() {
        return repository.findAll();
    }

    public List<Turma> listarAtivos() {
        return repository.findByAtivo(true);
    }

    public Turma buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Turma não encontrada: " + id));
    }

    public List<Turma> buscarPorDisciplina(Long disciplinaId) {
        return repository.findByDisciplinaId(disciplinaId);
    }

    public List<Turma> buscarPorProfessor(Long professorId) {
        return repository.findByProfessorId(professorId);
    }

    public List<Turma> buscarPorSemestre(String semestre) {
        return repository.findBySemestre(semestre);
    }

    public Turma criar(Turma turma) {
        turma.setAtivo(true);
        return repository.save(turma);
    }

    public Turma atualizar(Long id, Turma dados) {
        Turma existente = buscarPorId(id);
        existente.setCodigo(dados.getCodigo());
        existente.setSemestre(dados.getSemestre());
        existente.setVagas(dados.getVagas());
        existente.setDisciplinaId(dados.getDisciplinaId());
        existente.setProfessorId(dados.getProfessorId());
        return repository.save(existente);
    }

    public void desativar(Long id) {
        Turma turma = buscarPorId(id);
        turma.setAtivo(false);
        repository.save(turma);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        repository.deleteById(id);
    }
}