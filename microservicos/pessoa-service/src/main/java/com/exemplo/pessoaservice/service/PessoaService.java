package com.exemplo.pessoaservice.service;

import com.exemplo.pessoaservice.model.Pessoa;
import com.exemplo.pessoaservice.repository.PessoaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PessoaService {

    private final PessoaRepository repository;

    public PessoaService(PessoaRepository repository) {
        this.repository = repository;
    }

    public List<Pessoa> listarTodos() {
        return repository.findAll();
    }

    public List<Pessoa> listarAtivos() {
        return repository.findByAtivo(true);
    }

    public Pessoa buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pessoa não encontrada: " + id));
    }

    public Pessoa buscarPorCpf(String cpf) {
        return repository.findByCpf(cpf)
                .orElseThrow(() -> new RuntimeException("Pessoa com CPF não encontrada: " + cpf));
    }

    public List<Pessoa> buscarPorNome(String nome) {
        return repository.findByNomeContainingIgnoreCase(nome);
    }

    public Pessoa criar(Pessoa pessoa) {
        pessoa.setAtivo(true);
        return repository.save(pessoa);
    }

    public Pessoa atualizar(Long id, Pessoa dados) {
        Pessoa existente = buscarPorId(id);
        existente.setNome(dados.getNome());
        existente.setEmail(dados.getEmail());
        existente.setCpf(dados.getCpf());
        existente.setTelefone(dados.getTelefone());
        return repository.save(existente);
    }

    public void desativar(Long id) {
        Pessoa pessoa = buscarPorId(id);
        pessoa.setAtivo(false);
        repository.save(pessoa);
    }

    public void deletar(Long id) {
        buscarPorId(id);
        repository.deleteById(id);
    }
}