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
public class Turma {
    public String identificador;
    List<Aluno> alunos = new ArrayList<>();
    public String horario;
    public String local;
    public int limiteAlunos = 30;
    List<Professor> professor = new ArrayList<>();
    
    public Turma (String identificador, String horario, String local){
        this.identificador = identificador;
        this.horario = horario;
        this.local = local;
    }
    
    //Métodos
    
    public boolean definirLimiteDeAlunos(){
        System.out.println("O limite de alunos na turma eh de: " + this.limiteAlunos);
        System.out.println("Quantos alunos voce pretende inserir na turma? ");
        
        Scanner scanner = new Scanner (System.in);
        int inserirAlunos = scanner.nextInt();
        
        if (inserirAlunos > this.limiteAlunos){
            System.out.println("A quantidade que voce deseja inserir ultrapassa o limite de alunos na turma. ");
            return false;
        }
        else {
            System.out.println("A quantidade de alunos que voce deseja inserir, cabe na turma. ");
            return true;
        }
    }
    
    public void inserirProfessoresNaTurma(Professor professora){
        Professor [] vetor = new Professor [3];
        
        for (int i = 0; i < 3; i++){
            String nome; 
            String cpf;
            int idade;
            String genero;
            System.out.println("Digite o nome do professor que voce deseja inserir na turma: ");
            Scanner scanner = new Scanner (System.in);
            nome = scanner.nextLine();
            
            System.out.println("Digite o cpf do professor: ");
            cpf = scanner.nextLine();
            
            System.out.println("Digite a idade do professor: ");
            idade = scanner.nextInt();
             scanner.nextLine();
            
            System.out.println("Digite o genero do professor: ");
            genero = scanner.nextLine();
            
            vetor [i] = new Professor (nome, cpf, idade, genero);
            
            professor.add(vetor [i]);
            
            System.out.println("voce inseriu o professor na turma. ");
        }
    }
    
    public void inserirAlunosNaTurma(Aluno alunoa){
        Aluno [] vetor2 = new Aluno [3];
        
        for (int i = 0; i < 3; i++){
        String nome; 
            String cpf;
            int idade;
            String genero;
            String responsavel;
            
            System.out.println("Digite o nome do professor que voce deseja inserir na turma: ");
            Scanner scanner = new Scanner (System.in);
            nome = scanner.nextLine();
            
            
            System.out.println("Digite o cpf do professor: ");
            cpf = scanner.nextLine();
            
            System.out.println("Digite a idade do professor: ");
            idade = scanner.nextInt();
            scanner.nextLine();
            
            System.out.println("Digite o genero do professor: ");
            genero = scanner.nextLine();
            
            System.out.println("Digite o nome do responsavel do aluno");
            responsavel = scanner.nextLine();
            
            vetor2 [i] = new Aluno (nome, cpf, idade, genero, responsavel);
            
            alunos.add(vetor2 [i]);
            
            System.out.println("voce inseriu o aluno na turma. ");
        }
        
    }
    
    public void removerProfessoresNaTurma(){
        System.out.println("Por favor, digite o nome do professor que voce deseja remover da turma: ");
        Scanner scanner = new Scanner (System.in);
        String nome = scanner.nextLine();
        
        for(int i = 0; i < professor.size(); i++){
            Professor a = professor.get(i);
            
            if (a.nome.equals(nome)){
                professor.remove(i);
                System.out.println("O professor " + nome + "Esta removido da turma. ");
            }
        }
    }
    
    public void removerAlunosNaTurma(){
        System.out.println("Por favor, digite o nome do aluno que voce deseja remover da turma: ");
        Scanner scanner = new Scanner (System.in);
        String nome2 = scanner.nextLine();
        
        for(int i = 0; i < alunos.size(); i++){
            Aluno a = alunos.get(i);
            
            if (a.nome.equals(nome2)){
                alunos.remove(i);
                System.out.println("O aluno " + nome2 + "Esta removido da turma. ");
            }
        }
        
        
    
}
    }

