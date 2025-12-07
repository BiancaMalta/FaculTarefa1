package service;

import model.*;
import repository.GenericRepository;
import java.util.*;

public class AcademicoService {
    private final GenericRepository<Aluno> alunosRepo;
    private final GenericRepository<Professor> profRepo;
    private final GenericRepository<Curso> cursosRepo;
    private final GenericRepository<Turma> turmasRepo;

    public AcademicoService(GenericRepository<Aluno> a, GenericRepository<Professor> p, GenericRepository<Curso> c, GenericRepository<Turma> t){
        this.alunosRepo = a; this.profRepo = p; this.cursosRepo = c; this.turmasRepo = t;
    }

    public void cadastrarAluno(Aluno a){ alunosRepo.add(a); }
    public void cadastrarProfessor(Professor p){ profRepo.add(p); }
    public void cadastrarCurso(Curso c){ cursosRepo.add(c); }

    public Turma criarTurma(String cod, Professor prof, Curso curso){
        Turma tur = new Turma(cod, prof, curso);
        turmasRepo.add(tur);
        return tur;
    }

    public boolean matricularAlunoEmTurma(String matricula, String codTurma){
        Optional<Aluno> aluno = alunosRepo.find(a -> a.getMatricula().equals(matricula));
        Optional<Turma> turma = turmasRepo.find(t -> t.getCodigo().equals(codTurma));
        if (aluno.isPresent() && turma.isPresent()){
            turma.get().adicionarAluno(aluno.get());
            return true;
        }
        return false;
    }

    public List<Aluno> listarAlunos(){ return alunosRepo.list(); }
    public List<Professor> listarProfessores(){ return profRepo.list(); }
    public List<Curso> listarCursos(){ return cursosRepo.list(); }
    public List<Turma> listarTurmas(){ return turmasRepo.list(); }
}
