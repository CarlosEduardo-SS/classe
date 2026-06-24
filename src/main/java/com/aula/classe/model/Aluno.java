package com.aula.classe.model;

public class Aluno {
    
    private String nome;
    private int idade;
    private double nota;

    public Aluno(String nome, int idade, double nota) {
        this.nome = nome;
        this.idade = idade;
        this.nota = nota;
    }

    public String getNome() {

        return nome;
    }

    public int getIdade() {

        return idade;
    }

    public double getNota() {

        return nota;
    }

    public String verificarSituacao() {
        if (nota >= 7) {
            return "Aprovado";
        }else{
            return "Reprovado";
        }
    }
}
