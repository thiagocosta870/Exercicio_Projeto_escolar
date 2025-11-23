/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.projeto_escolar;

import java.util.Scanner;

/**
 *
 * @author Thiag
 */
public class Colaborador {
   public String nome;
   private String cpf;
   public int idade;
   private String genero;
   public String cargo;
   private double salario;
   public String escala;
   
   public Colaborador (String nome, String cpf, int idade, String genero, String cargo, double salario){
       this.nome = nome;
       this.cpf = cpf;
       this.idade = idade;
       this.genero = genero;
       this.cargo = cargo;
       this.salario = salario;
       
   }
   
   void verificarEscalaDeTrabalho(){

       System.out.println("Qual o seu cargo? (vigia, porteiro, faxineira) ");
       Scanner scanner = new Scanner (System.in);
       cargo = scanner.nextLine();
       
       if (cargo.equals("vigia")){
           escala = "Seg a Sex, 05:00 as 18:00";
           System.out.println(escala);
       }
       
       else if (cargo.equals("porteiro")){
           escala = "Seg a Sex, 07:00 as 18:00";
           System.out.println(escala);
       }
       else if (cargo.equals("faxineira")){
           escala = "Seg a Sab, 06:00 as 15:00";
           System.out.println(escala);
       }
   }
   void baterPonto(){
       System.out.println("Voce quer bater o ponto para qual horario? escolha entre esses: (horario_inicio, horario_almoco, horario_fim_de_almoco, fim_horario)");
       Scanner scanner = new Scanner (System.in);
       String horario = scanner.nextLine();
       
        if (horario.equals("horario_inicio")){
            System.out.println("Voce bateu o ponto para iniciar o trabalho as: 08:00");
        }
        else if(horario.equals("horario_almoco")){
            System.out.println("Voce bateu o ponto para ir almocar as: 12:00");
        }
        else if(horario.equals("horario_fim_de_almoco")){
            System.out.println("Voce bateu o ponto para voltar do almoco as: 13:00");
        }
        else if(horario.equals("fim_horario")){
            System.out.println("Voce bateu o ponto para finalizar o expediente as: 18:00");
        }
   }
   
}
