/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.projeto_escolar;

/**
 *
 * @author Thiag
 */
public class Projeto_escolar {

    public static void main(String[] args) {
    
        //Classe escola: 
        
        Escola escola1 = new Escola ("Escola senac" , "Lucas Carlos");
        
        System.out.println("Nome da escola: " + escola1.nome);
        System.out.println("O nome do diretor da escola eh: " + escola1.diretor);
        
        System.out.println("Matricular um aluno: ");
        escola1.matricularAluno();
        
        System.out.println("expulsar um aluno: ");
        escola1.expulsarAluno();
        
        // Classe professor:
        
        Professor professor1 = new Professor ("Luiz Carlos", "72589547366", 54, "Masculino");
        System.out.println("Nome do professor: " + professor1.nome);
        System.out.println("CPF do professor: " + professor1.cpf);
        System.out.println("Idade do professor: " + professor1.idade);
        System.out.println("Genero do professor: " + professor1.genero);
        
        System.out.println("Verificar as disciplinas: ");
        professor1.verificarDisciplinas();
        
        System.out.println("Verificar cronograma das disciplinas ");
        professor1.verificarCronogramaDasDisciplinas();
        
        // Classe aluno: 
        
        Aluno aluno1 = new Aluno ("Carlos Jose", "5265874466", 15, "Masculino", "Dona Maria");
        System.out.println("Nome do aluno: " + aluno1.nome);
        System.out.println("CPF do aluno" + aluno1.cpf);
        System.out.println("Idade do aluno: " + aluno1.idade);
        System.out.println("Genero do aluno: " + aluno1.genero);
        System.out.println("Responsavel do aluno: " + aluno1.responsavel);
        
        System.out.println("Consultar historico escolar: ");
        aluno1.consultarHistorico();
        
        System.out.println("Consultar comprovante de matricula: ");
        aluno1.consultarComprovanteDeMatricula();
        
        
        // Classe colaborador:
        
        Colaborador colaborador1 = new Colaborador ("Ze da luz", "85423265144", 62, "Masculino", "Vigia", 1.518);
        System.out.println("nome do colaborador: " + colaborador1.nome);
        System.out.println("Cargo do colaborador: " + colaborador1.cargo);
        System.out.println("Idade do colaborador: " + colaborador1.idade);
        
        System.out.println("Verificar escala de trabalho: ");
        colaborador1.verificarEscalaDeTrabalho();
        
        System.out.println("Bater ponto: ");
        colaborador1.baterPonto();
        
        //Classe disciplina: 
        
        Disciplina disciplina1 = new Disciplina ("Matematica", "08:00 as 10:00");
        System.out.println("Nome da disciplina: " + disciplina1.nome);
        
        System.out.println("Exibir grade de horarios: ");
        disciplina1.exibirGradeDeHorarios();
        
        System.out.println("Exibir professores: ");
        disciplina1.exibirProfessores();
        
        //Classe Turma: 
        
        Turma turma1 = new Turma ("Turma 'b'", "Manha", "Garanhuns-PE" );
        System.out.println("Identificador da turma: " + turma1.identificador);
        System.out.println("Local da turma: " + turma1.local);
        
        System.out.println("Definir limite de alunos");
        turma1.definirLimiteDeAlunos();
        
        System.out.println("Inserir professores na turma: ");
        turma1.inserirProfessoresNaTurma(professor1);
    }
}
