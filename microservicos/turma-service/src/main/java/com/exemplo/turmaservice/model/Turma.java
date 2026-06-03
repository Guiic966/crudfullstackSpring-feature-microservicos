package com.exemplo.turmaservice.model;

import jakarta.persistence.*;

@Entity
@Table(name = "turmas")
public class Turma {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String codigo;
    private String semestre;
    private int vagas;

    // Referências externas — só IDs, sem importar classes de outros serviços!
    private Long disciplinaId;
    private Long professorId;

    private boolean ativo;

    public Turma() {}

    public Turma(String codigo, String semestre, int vagas, Long disciplinaId, Long professorId, boolean ativo) {
        this.codigo = codigo;
        this.semestre = semestre;
        this.vagas = vagas;
        this.disciplinaId = disciplinaId;
        this.professorId = professorId;
        this.ativo = ativo;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getCodigo() { return codigo; }
    public void setCodigo(String codigo) { this.codigo = codigo; }

    public String getSemestre() { return semestre; }
    public void setSemestre(String semestre) { this.semestre = semestre; }

    public int getVagas() { return vagas; }
    public void setVagas(int vagas) { this.vagas = vagas; }

    public Long getDisciplinaId() { return disciplinaId; }
    public void setDisciplinaId(Long disciplinaId) { this.disciplinaId = disciplinaId; }

    public Long getProfessorId() { return professorId; }
    public void setProfessorId(Long professorId) { this.professorId = professorId; }

    public boolean isAtivo() { return ativo; }
    public void setAtivo(boolean ativo) { this.ativo = ativo; }
}