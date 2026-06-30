package com.aula.classe.model;

public class Aluno {

    private String nome;
    private int idade;
    private String curso;
    private double nota1;
    private double nota2;

    public Aluno(String nome, int idade, String curso, double nota1, double nota2) {
        this.nome = nome;
        this.idade = idade;
        this.curso = curso;
        this.nota1 = nota1;
        this.nota2 = nota2;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getCurso() {
        return curso;
    }

    public double getNota1() {
        return nota1;
    }

    public double getNota2() {
        return nota2;
    }

    public double getMedia() {
        return (nota1 + nota2) / 2;
    }

    public boolean isAprovado() {
        if (getMedia() >= 7) {
            return true;
        }else{
            return false;
        }
     }

    public String getSituacao() {
        if (isAprovado() == true) {
            return "Aprovado";
        }else{
            return "Reprovado";
        }
    }
}

