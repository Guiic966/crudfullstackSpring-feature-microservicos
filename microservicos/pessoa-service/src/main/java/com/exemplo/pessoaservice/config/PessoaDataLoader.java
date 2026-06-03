package com.exemplo.pessoaservice.config;

import com.exemplo.pessoaservice.model.Pessoa;
import com.exemplo.pessoaservice.repository.PessoaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class PessoaDataLoader implements CommandLineRunner {

    private final PessoaRepository repository;

    public PessoaDataLoader(PessoaRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        repository.save(new Pessoa("Ana Lima",     "ana.lima@email.com",     "111.111.111-11", "(11) 91111-1111", true));
        repository.save(new Pessoa("Bruno Souza",  "bruno.souza@email.com",  "222.222.222-22", "(11) 92222-2222", true));
        repository.save(new Pessoa("Carla Mendes", "carla.mendes@email.com", "333.333.333-33", "(11) 93333-3333", true));
        repository.save(new Pessoa("Diego Rocha",  "diego.rocha@email.com",  "444.444.444-44", "(11) 94444-4444", false));

        System.out.println(">>> PessoaDataLoader: 4 pessoas carregadas com sucesso!");
    }
}