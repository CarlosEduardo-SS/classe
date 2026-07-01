package com.aula.classe.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.aula.classe.model.Produto;
import com.aula.classe.model.Aluno;

@Controller
public class PageController {

    private List<Produto> produtos = new ArrayList<>();
    private List<Aluno> alunos = new ArrayList<>();

    @GetMapping("/produtos")
    public String listarProduto(Model model) {
        model.addAttribute("produtos", produtos);

        return "produtos";
    }

    @GetMapping("/produtos/novo")
    public String formularioProduto() {
        
        return "cadastro-produto";
    }

    @PostMapping("/produtos/cadastrar")
    public String cadastrarProduto(@RequestParam String nome,
                            @RequestParam double preco,
                            @RequestParam int quantidade,
                            Model model) {
                                
                                
        Produto produto = new Produto(nome, preco, quantidade);

        if (nome.isBlank() || preco < 0 || quantidade < 0) {
            model.addAttribute("erro", "Dados inválidos. Verifique os campos.");
            return "cadastro-produto";
        }
                                
        produtos.add(produto);
                                
        return "redirect:/produtos";
    }

    @GetMapping("/alunos")
    public String listarAluno(Model model) {
        model.addAttribute("alunos", alunos);

        return "alunos";
    }

    @GetMapping("/alunos/novo")
    public String formularioAluno() {
        
        return "formulario-alunos";
    }

    @PostMapping("/alunos/cadastrar")
    public String cadastrarAluno(@RequestParam String nome,
                            @RequestParam int idade,
                            @RequestParam double media,
                            Model model) {
                                    
        Aluno aluno = new Aluno(nome, idade, media);

        if (nome.isBlank() || idade < 0 || media < 0) {
            model.addAttribute("erro", "Dados inválidos. Verifique os campos.");
            return "formulario-alunos";
        }

        alunos.add(aluno);
                        
        return "redirect:/alunos";
    }
}    
    