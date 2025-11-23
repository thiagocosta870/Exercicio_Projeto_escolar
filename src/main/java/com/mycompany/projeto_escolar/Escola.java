/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projeto_escolar;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author Thiag
 */
public class Escola {
    String nome = "Escola Senac";
    String cpf;
    String diretor = "Lucas Carlos";
    String genero;
    String cargo;
    float salario;
    String responsavel;
    String nomeExpulsarAluno;
    String nomeExpulsarProfessor;
    String nomeSuspenderProfessor;
    String nomeDemitirColaborador;
    String nomeSuspenderColaborador;
    int idade;
    List<Professor> professores = new ArrayList<>();
    List<Turma>  turmas = new ArrayList<>();
    List<Aluno>  alunos = new ArrayList<>();
    List<Colaborador> colaboradores  = new ArrayList<>();
    
    
    public Escola (String nome, String diretor){
        this.nome = "Escola Senac";
        this.diretor = "Lucas Carlos";
        
    }
    
    //Métodos
     
        public void matricularAluno(){
        Aluno [] vetor = new Aluno [3];
        
        
        for (int i = 0; i < 3; i++){    
        System.out.println("Por favor, digite seu nome: ");
        Scanner scanner = new Scanner (System.in);
        nome = scanner.nextLine();
        
        
        
        System.out.println("Por favor, digite o CPF do aluno: ");
        cpf = scanner.nextLine();
        
        System.out.println("Por favor, digite a idade do aluno: ");
        idade = scanner.nextInt();
        scanner.nextLine();
        
        System.out.println("Por favor, diogite o genero do estudante");
        genero = scanner.nextLine();
        
        System.out.println("Por favor, digite o nome do respondavel do aluno: ");
        responsavel = scanner.nextLine();
        
        vetor[i] = new Aluno (nome,cpf, idade, genero, responsavel);
        
        alunos.add(vetor[i]);
        
        System.out.println("Voce matriculou o aluno ");
    }}
    
    public void expulsarAluno(){
        System.out.println("Por favor, digite o nome do aluno que voce deseja expulsar: ");
        Scanner scanner = new Scanner (System.in);
        nomeExpulsarAluno = scanner.nextLine();
        
        for (int i = 0; i < alunos.size(); i++){
            Aluno a = alunos.get(i);
                if (a.nome.equals(nomeExpulsarAluno)){
                alunos.remove(i);
                System.out.println("O aluno, " + nomeExpulsarAluno + "esta expulso. ");
                }else {
                System.out.println("Aluno nao encontrado");
                }
        }
    }
    
    public void orientarAluno(){
        System.out.println("O aluno esta sendo orientado pela rede municipal de ensino. ");
        
    }
    
    public void contratarProfesor(Professor professor1){
        Professor [] vetor2 = new Professor [3];
        
        for (int i =0; i < 3; i++){
            System.out.println("Digite o nome do professor: ");
            Scanner scanner = new Scanner (System.in);
            nome = scanner.nextLine();
            
            System.out.println("Digite o cpf do professor: ");
            cpf = scanner.nextLine();
            
            System.out.println("Digite a idade do professor: ");
            idade = scanner.nextInt();
            
            System.out.println("Digite o genero do professor: ");
            genero = scanner.nextLine();
            
            vetor2 [i] = new Professor (nome, cpf, idade, genero);
            
            professores.add(vetor2 [i]);
            
            System.out.println("voce contratou o professor. ");
        
        }
        
        
    }
    
    public void demitirProfessor(){
        System.out.println("Por favor, digite o nome do professor que voce deseja demitir: ");
        Scanner scanner = new Scanner (System.in);
        nomeExpulsarProfessor = scanner.nextLine();
        
        for (int i = 0; i < professores.size(); i++){
            Professor a = professores.get(i);
                if(a.nome.equals(nomeExpulsarProfessor)){
                    professores.remove(i);
                    System.out.println("O professor " + nomeExpulsarProfessor + "Esta ddemitido. ");
                    
                }
        }
        
    }
    
    public boolean suspenderProfessor(){
        
        System.out.println("Por favor, digite o nome do professor para saber se ele está suspenso: ");
        Scanner scanner = new Scanner (System.in);
        nomeSuspenderProfessor = scanner.nextLine();
        
        for (int i = 0; i < professores.size(); i++){
            
            Professor a = professores.get(i);
                if (a.nome.equals(nomeSuspenderProfessor)){
                    System.out.println("O professor nao esta suspenso. ");
                    return false;
                }
        }
         System.out.println("O professor esta suspenso");
         return true;
    }
    
    public void contratarColaborador(Colaborador colaborador1){
        Colaborador [] vetor3 = new Colaborador [3];
        
        for (int i = 0; i < 3; i++){
            System.out.println("Por favor, digite o nome do colaborador que voce deseja contratar: ");
            Scanner scanner = new Scanner (System.in);
            nome = scanner.nextLine();
            
            System.out.println("Por favor, digite o CPF do colaborador: ");
            cpf = scanner.nextLine();
            
            System.out.println("Por favor, digite a idade do colaborador que voce deseja contratar: ");
            idade = scanner.nextInt();
            
            System.out.println("Por favor, digite o genero do colaborador que voce vai contratar: ");
            genero = scanner.nextLine();
            
            System.out.println("Por favor, digite o cargo do colaborador que voce deseja contratar: ");
            cargo = scanner.nextLine();
            
            System.out.println("Por favor, digite o salario do colaborador que voce vai contratar: ");
            salario = scanner.nextFloat();
            
            vetor3 [i] = new Colaborador (nome, cpf, idade, genero, cargo, salario);
            
            colaboradores.add(vetor3 [i]);
            System.out.println("Voce contratou o colaborador. ");
        }
        
        
    }
    
    public void demitirColaborador(){
        
        System.out.println("Digite o nome do colaborador que voce deseja demitir: ");
        Scanner scanner = new Scanner (System.in);
        nomeDemitirColaborador = scanner.nextLine();
        
        
        for (int i = 0; i < colaboradores.size(); i++){
            Colaborador a = colaboradores.get(i);
            if (a.nome.equals(nomeDemitirColaborador)){
                colaboradores.remove(i);
                System.out.println("O colaborador esta expulso. ");
            }
        }
        
    }
    
    public boolean suspenderColaborador(){
        
        System.out.println("Por favor, digite o nome do colaborador, para saber se ele esta suspenso: ");
        Scanner scanner = new Scanner (System.in);
        nomeSuspenderColaborador = scanner.nextLine();
        
        for (int i = 0; i < colaboradores.size(); i++){
            Colaborador a = colaboradores.get(i);
            
            if (a.nome.equals(nomeSuspenderColaborador)){
                System.out.println("O colaborador nao esta suspenso");
                return false;
            }
        }
        System.out.println("O colaborador esta suspenso ");
        return true;
        
    }
    
    public void definirEscalaColaborador(){
        System.out.println("Digite o nome do colaborador: ");
        Scanner scanner = new Scanner (System.in);
        String nome = scanner.nextLine();
        
        for(int i = 0; i < colaboradores.size(); i++){
            Colaborador a = colaboradores.get(i);
            
            if (a.nome.equals(nome)){
                System.out.println("Digite o horario (Ex: De 05:00 ate 16:00");
                a.escala = scanner.nextLine();
                System.out.println("Escala registrada.");
            }
        }
    }
    
}
