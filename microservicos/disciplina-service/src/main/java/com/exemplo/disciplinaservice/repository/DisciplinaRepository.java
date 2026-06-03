package com.exemplo.disciplinaservice.repository;

import com.exemplo.disciplinaservice.model.Disciplina;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface DisciplinaRepository extends JpaRepository<Disciplina, Long> {

    List<Disciplina> findByCursoId(Long cursoId);

    List<Disciplina> findByAtivo(boolean ativo);

    List<Disciplina> findByNomeContainingIgnoreCase(String nome);
}