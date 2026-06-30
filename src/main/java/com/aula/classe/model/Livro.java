package com.aula.classe.model;

public class Livro {

    private String titulo;
    private String autor;
    private int ano;
    private boolean disponivel = true;

    public Livro(String titulo, String autor, int ano, boolean disponivel) {
        this.titulo = titulo;
        this.autor = autor;
        this.ano = ano;
        this.disponivel = disponivel;
    }

    public String getTitulo(){
        return titulo;
    }

    public String getAutor(){
        return autor;
    }

    public int getAno(){
        return ano;
    }

    public boolean getDisponivel(){
        return disponivel;
    } 

    public String getStatus() {
        if (disponivel == true) {
            return "O Livro está disponivel!";
        } else {
            return "O Livro não está disponivel!";
        }
    }
}

