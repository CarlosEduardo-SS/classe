package com.aula.classe.model;

public class Aluno {
    private String nome;
    private String curso;
    private double media;

    public Aluno(String nome, String curso, double media) {
        this.nome = nome;
        this.curso = curso;
        this.media = media;
    }

    public String getNome(){
        return nome;
    }

    public String getCurso(){
        return curso;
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
