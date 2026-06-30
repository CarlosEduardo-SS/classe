package com.aula.classe.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.aula.classe.model.Aluno;
import com.aula.classe.model.Livro;
import com.aula.classe.model.Produto;

@Controller
public class PageController {
    
    //A página não precisa recebercada atributo separadamente pois o objeto é enviado pelo model, e as informações recebidas na página são alteradas diretamente no controller, sendo enviadas pelo método Get. Assim não é necessário criar um um atributo para cada mudança.

    @GetMapping("/produto")
    public String produto(Model model) {

        Produto produto = new Produto("Teclado", 120.0, 5);

        model.addAttribute("produto", produto);

        return "produto";
    }

    @GetMapping("/cadastro")
    public String cadastro() {
        return "cadastro";
    }

    @PostMapping("/resultado")
    public String resultado(@RequestParam String nome,
                            @RequestParam double preco,
                            @RequestParam int quantidade,
                            Model model) {
        Produto produto = new Produto(nome, preco, quantidade);

        model.addAttribute("produto", produto);

        return "resultado";
    }

    @GetMapping("/lista_de_produtos")
    public String listaDeProdutos(Model model) {
        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Teclado", 120.0, 5));
        produtos.add(new Produto("Mouse", 80.0, 10));
        produtos.add(new Produto("Monitor", 900.0, 2));

        model.addAttribute("produtos", produtos);

        return "lista_de_produtos";
    }

    @GetMapping("/aluno")
    public String aluno() {

        return "aluno";
    }

    @PostMapping("/aluno-resultado")
    public String alunoResultado(@RequestParam String nome,
                                @RequestParam int idade,
                                @RequestParam String curso,
                                @RequestParam double nota1,
                                @RequestParam double nota2,
                                Model model) {
        Aluno aluno = new Aluno(nome, idade, curso, nota1, nota2);

        model.addAttribute("aluno", aluno);
        
        return "aluno-resultado";
    }

    @GetMapping("/livro")
    public String livro(Model model) {
        List<Livro> livros = new ArrayList<>();

        livros.add(new Livro("Dom Casmurro", "Machado de Assis", 1899, true));
        livros.add(new Livro("O Pequeno Príncipe", "Antoine de Saint-Exupéry", 1943, false));

        model.addAttribute("livros", livros);

        return "livro";
    }

    // @PostMapping("/livro-resultado")
    // public String livroResultado(@RequestParam String titulo,
    //                             @RequestParam String autor,
    //                             @RequestParam int ano,
    //                             @RequestParam boolean disponivel,
    //                             Model model) {
    //     Livro livro = new Livro(titulo, autor, ano, disponivel);

    //     model.addAttribute("livro", livro);
        
    //     return "livro-resultado";
    // }

    @GetMapping("/produto/cadastrar")
    public String formularioProduto() {

        return "formulario-produto";
    }

    @PostMapping("/produto/confirmação")
    public String produtoConfirmacao(@RequestParam String nome,
                                @RequestParam double preco,
                                @RequestParam int quantidade,
                                Model model) {

        Produto produto = new Produto(nome, preco, quantidade);

        model.addAttribute("produto", produto);
        
        return "produto-confirmacao";
    }

    // @GetMapping("/resumo")
    // public String resumo() {

    //     List<Produto> produtos = new ArrayList<>();

    //         produtos.add(new Produto("Teclado", 120.0, 5));

    //     List<Aluno> alunos = new ArrayList<>();

    //         alunos.add(new Aluno());

    //     List<Livro> livros = new ArrayList<>();

    //         livros.add(new Livro("Dom Casmurro", "Machado de Assis", 1899, true));

    //     return "resumo";
    // }

     @GetMapping("/resumo")
    public String resumo(Model model) {

        Produto produto = new Produto("Notebook", 3500.00, 2);

        Aluno aluno = new Aluno("Pedro", 18, "Java web", 9.6, 8.9);

        Livro livro = new Livro("Dom Casmurro", "Machado de Assis", 1899, true);

        model.addAttribute("produto", produto);
        model.addAttribute("aluno", aluno);
        model.addAttribute("livro", livro);

        return "resumo";
    }

}