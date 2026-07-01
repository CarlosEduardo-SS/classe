package com.aula.classe.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.aula.classe.model.Aluno;
import com.aula.classe.model.Produto;


@Controller
public class PageController {

    //O th:each pega a lista de produtos enviada pelo controller e repete no HTML para cada produto que foi adicionado na lista. Assim apenas uma linha de th:each é suficiente.

    @GetMapping("/produtos")
    public String produtos(Model model) {

        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Teclado", 120.0, 5));
        produtos.add(new Produto("Mouse", 80.0, 10));
        produtos.add(new Produto("Monitor", 900.0, 2));
        produtos.add(new Produto("TV", 1200.0, 3));
        produtos.add(new Produto("Soundbar", 450.0, 7));
        produtos.add(new Produto("Sofá", 875.0, 4));
        produtos.add(new Produto("Mesa", 325.0, 23));
        produtos.add(new Produto("Cadeira", 247.0, 15));

        model.addAttribute("produtos", produtos);
        model.addAttribute("quantidadeProdutos", produtos.size());

        double totalGeral = 0;
        for (Produto produto : produtos) {
        totalGeral += produto.getTotal();
        }
        
        model.addAttribute("totalGeral", totalGeral);

        return "produtos";
    }

    @GetMapping("/alunos")
    public String alunos(Model model) {

        List<Aluno> alunos = new ArrayList<>();

        alunos.add(new Aluno("Carlos", "Java Web", 9));
        alunos.add(new Aluno("Junior", "CSS", 6));
        alunos.add(new Aluno("Kalebe", "Java", 7.1));
        alunos.add(new Aluno("João", "Python", 4.7));

        model.addAttribute("alunos", alunos);

        return "alunos";
    }

    @GetMapping("/")
    public String index() {

        return "index";
    }

    @GetMapping("/produtos-vazia")
    public String produtosVazia(Model model) {

        List<Produto> produtos = new ArrayList<>();

        model.addAttribute("produtos", produtos);

        return "produtos-vazia";
    }
}