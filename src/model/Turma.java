package model;

import java.util.*;

public class Turma {
    private String codigo;
    private Professor professor;
    private Curso curso;
    private List<Aluno> alunos = new ArrayList<>();

    public Turma(String codigo, Professor professor, Curso curso) {
        this.codigo = codigo;
        this.professor = professor;
        this.curso = curso;
    }

    public void adicionarAluno(Aluno a){ alunos.add(a); }
    public boolean removerAlunoPorMatricula(String m){ return alunos.removeIf(a -> a.getMatricula().equals(m)); }
    public String resumo(){ return "Turma " + codigo + " | " + curso.getNome() + " | Prof: " + professor.getNome() + " | Alunos: " + alunos.size(); }
    public String getCodigo(){ return codigo; }
    public List<Aluno> getAlunos(){ return Collections.unmodifiableList(alunos); }
}
