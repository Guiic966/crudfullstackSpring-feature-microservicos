package com.exemplo.cursoservice.service;

import com.exemplo.cursoservice.model.Curso;
import com.exemplo.cursoservice.repository.CursoRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CursoService {

    private final CursoRepository repository;

    public CursoService(CursoRepository repository) {
        this.repository = repository;
    }

    public List<Curso> listarTodos() {
        return repository.findAll();
    }

    public List<Curso> listarAtivos() {
        return repository.findByAtivo(true);
    }

    public Curso buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso não encontrado: " + id));
    }

    public List<Curso> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    public List<Curso> buscarPorCargaHoraria(int cargaHoraria) {
        return repository.findByCargaHorariaLessThanEqual(cargaHoraria);
    }

    public Curso criar(Curso curso) {
        curso.setAtivo(true);
        return repository.save(curso);
    }

    public Curso atualizar(Long id, Curso dados) {
        Curso existente = buscarPorId(id);
        existente.setNome(dados.getNome());
        existente.setDescricao(dados.getDescricao());
        existente.setCargaHoraria(dados.getCargaHoraria());
        return repository.save(existente);
    }

    public void desativar(Long id) {
        Curso curso = buscarPorId(id);
        curso.setAtivo(false);
        repository.save(curso);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        repository.deleteById(id);
    }
}