package com.exemplo.turmaservice.config;

import com.exemplo.turmaservice.model.Turma;
import com.exemplo.turmaservice.repository.TurmaRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class TurmaDataLoader implements CommandLineRunner {

    private final TurmaRepository repository;

    public TurmaDataLoader(TurmaRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        repository.save(new Turma("AED-2024-1", "2024.1", 40, 1L, 1L, true));
        repository.save(new Turma("MOD-2024-1", "2024.1", 35, 2L, 2L, true));
        repository.save(new Turma("ML-2024-2",  "2024.2", 30, 3L, 3L, true));
        repository.save(new Turma("REQ-2024-1", "2024.1", 40, 4L, 1L, false));

        System.out.println(">>> TurmaDataLoader: 4 turmas carregadas com sucesso!");
    }
}