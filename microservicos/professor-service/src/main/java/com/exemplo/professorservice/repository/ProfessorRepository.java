package com.exemplo.professorservice.repository;

import com.exemplo.professorservice.model.Professor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// O Spring gera todo o SQL automaticamente pelo nome dos métodos — sem SQL manual!
public interface ProfessorRepository extends JpaRepository<Professor, Long> {

    // SELECT * FROM professores WHERE disciplina_id = ?
    List<Professor> findByDisciplinaId(Long disciplinaId);

    // SELECT * FROM professores WHERE ativo = ?
    List<Professor> findByAtivo(boolean ativo);

    // SELECT * FROM professores WHERE especialidade = ?
    List<Professor> findByEspecialidade(String especialidade);
}