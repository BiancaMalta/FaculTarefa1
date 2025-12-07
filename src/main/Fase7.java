package main;

import repository.GenericRepository;
import service.AcademicoService;
import ui.Menu;
import model.*;

public class Fase7 {
    public static void main(String[] args) {
        var alunosRepo = new GenericRepository<Aluno>();
        var profRepo = new GenericRepository<Professor>();
        var cursosRepo = new GenericRepository<Curso>();
        var turmasRepo = new GenericRepository<Turma>();

        var service = new AcademicoService(alunosRepo, profRepo, cursosRepo, turmasRepo);

        // Dados fixos
        service.cadastrarAluno(new Aluno("Bianca Santana Soares Malta", "24411887-5", "Análise e Desenvolvimento de Sistemas"));
        service.cadastrarProfessor(new Professor("Amanda Melo", "Programação", "PROF-123"));
        service.cadastrarCurso(new Curso("Aplicando Orientação a Objetos", "AOO54_2025", 60));

        new Menu(service).start();
    }
}
