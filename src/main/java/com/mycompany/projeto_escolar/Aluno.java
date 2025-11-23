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
public class Aluno {
    public String nome;
    public String cpf;
    public int idade;
    public String genero;
    public String responsavel;
    public double notas;
    public String matricula;
    List <Disciplina> disciplina = new ArrayList<>();
    Turma turma;
    Scanner scanner = new Scanner (System.in);
    
    public Aluno (String nome, String cpf, int idade, String genero, String responsavel){
        this.nome = nome;
        this.cpf = cpf;
        this.idade = idade;
        this.genero = genero;
        this.responsavel = responsavel;
        this.matricula = "08945/2025";
        this.turma = turma;
    }
    
    //métodos:
    
    void verSuasNotas(){
        
        System.out.println("Digite seu nome: ");
        String nomeAluno = scanner.nextLine();
        
            System.out.println("As notas de: " + nomeAluno + " sao: ");
            System.out.println("Matematica : 8,5 ");
            System.out.println("Portugues : 5,0 ");
            System.out.println("Ingles : 10,0 ");
        
    }
    
    void consultarFrequencia(){
        System.out.println("Digite seu nome: ");
        String nomeAluno = scanner.nextLine();
        
        System.out.println("A frequencia do aluno " + nomeAluno +  " eh de 74% ");
    }
            
    void consultarHistorico(){
        System.out.println("Digite seu nome: ");
        String nomeAluno = scanner.nextLine();
        
        System.out.println("Aqui esta o historico escolar do aluno " + nomeAluno + " 2022: sexto ano, Aluno aprovado ");
        System.out.println("2023: setimo ano, Aluno aprovado (Recuperacao em 2 materias)");
        System.out.println("2024: oitavo ano, Aluno aprovado");
        System.out.println("2025: Em andamento");
    }        
            
    void consultarComprovanteDeMatricula(){
        System.out.println("Digite seu nome: ");
        String nomeAluno = scanner.nextLine();
        System.out.println("O numero da matricula do estudante " + nomeAluno+ "eh : " );
        System.out.println(this.matricula);
        
    }        
            
    void consultarGradeDeHorarios(){
        System.out.println("Digite seu nome: ");
        String nomeAluno = scanner.nextLine();
        
        System.out.println("O aluno " + nomeAluno + "Tem aula de seg a sex (08:00 as 12:00)");
        
        
    }        
            
    
}
