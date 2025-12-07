package ui;

import service.AcademicoService;
import model.*;
import java.util.*;

public class Menu {
    private final AcademicoService service;
    private final Scanner sc = new Scanner(System.in);

    public Menu(AcademicoService service){ this.service = service; }

    public void start(){
        int op;
        do {
            System.out.println("\n== SGE (Camadas) ==");
            System.out.println("1. Cadastrar aluno");
            System.out.println("2. Cadastrar professor");
            System.out.println("3. Cadastrar curso");
            System.out.println("4. Criar turma");
            System.out.println("5. Matricular aluno em turma");
            System.out.println("6. Listar resumos");
            System.out.println("0. Sair");
            System.out.print("Opção: ");
            op = lerInt();

            switch(op){
                case 1 -> cadastrarAluno();
                case 2 -> cadastrarProfessor();
                case 3 -> cadastrarCurso();
                case 4 -> criarTurma();
                case 5 -> matricular();
                case 6 -> listarResumos();
                case 0 -> System.out.println("Encerrando...");
                default -> System.out.println("Opção inválida");
            }
        } while (op != 0);
    }

    private int lerInt(){
        try { 
            int valor = Integer.parseInt(sc.nextLine());
            return valor;
        } catch(Exception e){ 
            return -1; 
        }
    }

    private void cadastrarAluno(){
        System.out.print("Nome: "); 
        String nome = sc.nextLine();
        System.out.print("Matrícula: "); 
        String mat = sc.nextLine();
        System.out.print("Curso: "); 
        String curso = sc.nextLine();
        service.cadastrarAluno(new Aluno(nome, mat, curso));
        System.out.println("Aluno cadastrado.");
    }

    private void cadastrarProfessor(){
        System.out.print("Nome: "); 
        String nome = sc.nextLine();
        System.out.print("Especialidade: "); 
        String esp = sc.nextLine();
        System.out.print("Registro: "); 
        String reg = sc.nextLine();
        service.cadastrarProfessor(new Professor(nome, esp, reg));
        System.out.println("Professor cadastrado.");
    }

    private void cadastrarCurso(){
        System.out.print("Nome: "); 
        String nome = sc.nextLine();
        System.out.print("Código: "); 
        String cod = sc.nextLine();
        System.out.print("Carga horária: "); 
        int ch = lerInt();
        service.cadastrarCurso(new Curso(nome, cod, ch));
        System.out.println("Curso cadastrado.");
    }

    private void criarTurma(){
        System.out.print("Código da turma: "); 
        String codT = sc.nextLine();
        System.out.print("Registro do professor: "); 
        String reg = sc.nextLine();
        System.out.print("Código do curso: "); 
        String codC = sc.nextLine();

        Optional<Professor> prof = service.listarProfessores().stream()
            .filter(p -> p.getRegistro().equals(reg))
            .findFirst();
        Optional<Curso> curso = service.listarCursos().stream()
            .filter(c -> c.getCodigo().equals(codC))
            .findFirst();

        if (prof.isPresent() && curso.isPresent()){
            service.criarTurma(codT, prof.get(), curso.get());
            System.out.println("Turma criada.");
        } else {
            System.out.println("Professor ou curso não encontrado.");
        }
    }

    private void matricular(){
        System.out.print("Matrícula do aluno: "); 
        String mat = sc.nextLine();
        System.out.print("Código da turma: "); 
        String cod = sc.nextLine();
        boolean ok = service.matricularAlunoEmTurma(mat, cod);
        System.out.println(ok ? "Aluno matriculado." : "Falha na matrícula.");
    }

    private void listarResumos(){
        System.out.println("\n-- Alunos --");
        service.listarAlunos().forEach(System.out::println);
        System.out.println("\n-- Professores --");
        service.listarProfessores().forEach(System.out::println);
        System.out.println("\n-- Cursos --");
        service.listarCursos().forEach(System.out::println);
        System.out.println("\n-- Turmas --");
        service.listarTurmas().forEach(t -> System.out.println(t.resumo()));
    }
}