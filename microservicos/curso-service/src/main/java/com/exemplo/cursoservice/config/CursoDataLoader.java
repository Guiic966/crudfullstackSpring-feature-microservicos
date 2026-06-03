package com.exemplo.cursoservice.config;

import com.exemplo.cursoservice.model.Curso;
import com.exemplo.cursoservice.repository.CursoRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class CursoDataLoader implements CommandLineRunner {

    private final CursoRepository repository;

    public CursoDataLoader(CursoRepository repository) {
        this.repository = repository;
    }

    @Override
    public void run(String... args) throws Exception {
        repository.save(new Curso("Engenharia de Software",   "Curso focado em desenvolvimento de sistemas", 3600, true));
        repository.save(new Curso("Banco de Dados",           "Modelagem e administração de bancos",         2400, true));
        repository.save(new Curso("Inteligência Artificial",  "Machine learning e redes neurais",            3000, true));
        repository.save(new Curso("Redes de Computadores",    "Infraestrutura e protocolos de rede",         1800, false));

        System.out.println(">>> CursoDataLoader: 4 cursos carregados com sucesso!");
    }
}