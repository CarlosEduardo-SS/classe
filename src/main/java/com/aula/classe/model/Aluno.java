package com.aula.classe.model;

public class Aluno {
    private String nome;
    private int idade;
    private double media;

    public Aluno(String nome, int idade, double media) {
        this.nome = nome;
        this.idade = idade;
        this.media = media;
    }

    public String getNome(){
        return nome;
    }

    public int getIdade(){
        return idade;
    }

    public double getMedia(){
        return media;
    }

    public String getSituacao(){
        if (getMedia() >= 7) {
            return "Aprovado";
        }else {
            return "Reprovado";
        }
    }
}
