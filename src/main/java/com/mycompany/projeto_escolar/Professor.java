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
public class Professor {
    public String nome;
    public String cpf;
    public int idade;
    public String genero;
    List<Disciplina> disciplina = new ArrayList<>();
    List<Turma> turmas = new ArrayList<>();
    List<Aluno> alunos = new ArrayList<>();
    public double salario;
    Scanner scanner = new Scanner (System.in);
    
    public Professor (String nome, String cpf, int idade, String genero){
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
        this.genero = genero;
        this.salario = salario;
   }


//métodos
    
    void verificarDisciplinas(){
        System.out.println("Digite o nome do professor, para verificar as disciplinas dele ('professor lucas souza' ou 'professor  matheus roberto'  " );
        Scanner scanner = new Scanner (System.in);
        String nomeProfessor = scanner.nextLine();
         if (nomeProfessor.equals("professor lucas souza")){
             System.out.println("As disciplinas do professor: " + nomeProfessor + " sao: Matematica e Geometria. ");
             
         }
         else if (nomeProfessor.equals("professor  matheus roberto")){
             System.out.println("As disciplinas do professor: " + nomeProfessor + "sao: Portugues e Historia. ");
         }
         else{
             System.out.println("Professor nao encontrado.");
         }
        
    }
    
    void inserirNotas(){
        System.out.println("Digite o nome do aluno que voce quer inserir as notas: ");
        String nomeDoAluno = scanner.nextLine();
        
        for (int i = 0; i < 4; i++){
        System.out.println("Digite a nota" + i +  "do aluno: " + nomeDoAluno + " : ");
        int notaDoAluno = scanner.nextInt();    
        }
        System.out.println("As notas foram registradas. ");
    }
    
    void colocarPresenca(){
        System.out.println("Digite o nome do aluno que voce quer inserir presenca: ");
        String nomeDoAluno = scanner.nextLine();
        
        System.out.println("Presenca do aluno: " + nomeDoAluno + " Registrada. ");
        
    }
    
    void verificarCronogramaDasDisciplinas(){
        
        System.out.println("Digite a disciplina que voce deseja saber o cronograma ('matematica','portugues', 'ingles' : ");
        String disciplina = scanner.nextLine();
        
        if (disciplina.equals ("matematica")){
            System.out.println("As aulas da disciplina de matematica acontecem de Quarta a Sexta, das 09:00 ate as 11:00");
        }
        else if (disciplina.equals ("portugues")){
            System.out.println("As aulas de portugues acontecem de Segunda a Quarta, das 09:00 ate as 11:00");
        }
        else if (disciplina.equals("ingles")){
            System.out.println("As aulas de ingles acontecem na Segunda, das 08:00 ate as 12:00");
        }
        else {
            System.out.println("Disciplina nao encontrada. ");
        } 
    }
    
    boolean verificarPresenca(){
        System.out.println("Digite o nome do aluno para verificar a presenca: ");
        String nomeAluno = scanner.nextLine();
        
        System.out.println("O aluno " + nomeAluno + "Estava presente hoje. ");
        return true;
        
    }
    
    void definirSituacaoAcademidaDoAluno(){
        
        System.out.println("Digite o nome do aluno: ");
        String nomeAluno2 = scanner.nextLine();
        
        System.out.println("Qual foi a media final de " + nomeAluno2 + " ? ");
        float media = scanner.nextFloat();
        
        if (media <= 7.0){
            System.out.println("O aluno " + nomeAluno2 + "Esta aprovado !!");
        }
        else {
            System.out.println("O aluno " + nomeAluno2 + "Esta reprovado !!" );
        }
        
    }


}