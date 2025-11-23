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
public class Disciplina {
    public String nome;
    public String horario;
    List<Professor> professor = new ArrayList<>();
    List<Turma> turma = new ArrayList<>();
    List<Aluno> aluno = new ArrayList<>();
    
    public Disciplina ( String nome, String horario){
        this.nome = nome;
        this.horario = horario;
    }
    
    //métodos
    
    public void exibirGradeDeHorarios(){
        String disciplinaEscolhida;
        System.out.println("Voce quer saber a grade de horarios de qual disciplina? (matematica, portugues, artes )");
        Scanner scanner = new Scanner (System.in);
        disciplinaEscolhida = scanner.nextLine();
        
        if (disciplinaEscolhida.equals("matematica")){
            System.out.println("A grade de horarios da disciplina de matematica eh: De Quarta a Sexta, das 09:00 ate as 11:00");
        }
        else if (disciplinaEscolhida.equals("portugues")){
            System.out.println("A grade de horarios da disciplina de portugues eh: De Segunda a Quarta, das 09:00 ate as 11:00");
        }
        else if (disciplinaEscolhida.equals("artes")){
            System.out.println("A grade de horarios de artes eh: Sexta, das 10:00 ate as 11:00");
        }
    }
    
    public void exibirProfessores(){
        String professorDisciplina;
        System.out.println("Voce deseja saber quais sao os professores de qual disciplina? ('matematica', 'portugues', 'artes')   ");
        Scanner scanner = new Scanner (System.in);
        professorDisciplina = scanner.nextLine();
        
        if (professorDisciplina.equals("matematica")){
            System.out.println("Os professores(as) da disciplina de matematica sao: Prof. Lucas Souza, Prof. Matheus Roberto e Prof.(a) Luiza Costa ");
        }
        else if (professorDisciplina.equals("portugues")){
            System.out.println("Os professores de portugues sao: Prof(a) Ana Paula e Prof.Luiz Souza. ");
        }
        else if (professorDisciplina.equals("artes")){
            System.out.println("O professor de artes eh: Prof. Alexandre Luiz. ");
            
        }   
    }
}
