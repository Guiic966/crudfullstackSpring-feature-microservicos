package com.exemplo.disciplinaservice.config;

import com.exemplo.disciplinaservice.model.Disciplina;
import com.exemplo.disciplinaservice.repository.DisciplinaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DisciplinaDataLoader implements CommandLineRunner {

    private final DisciplinaRepository repository;

    public DisciplinaDataLoader(DisciplinaRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        repository.save(new Disciplina("Algoritmos e Estruturas de Dados", "Lógica e complexidade computacional", 80,  1L, true));
        repository.save(new Disciplina("Modelagem de Dados",               "Entidade-Relacionamento e SQL",       60,  2L, true));
        repository.save(new Disciplina("Aprendizado de Máquina",           "Regressão, classificação e clustering",90, 3L, true));
        repository.save(new Disciplina("Engenharia de Requisitos",         "Elicitação e documentação de req.",    60,  1L, false));

        System.out.println(">>> DisciplinaDataLoader: 4 disciplinas carregadas com sucesso!");
    }
}