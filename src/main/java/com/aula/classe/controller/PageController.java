package com.aula.classe.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import com.aula.classe.model.Produto;

@Controller
public class PageController {

    @GetMapping("/produtos")
    public String produtos(Model model) {

        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Teclado", 120.0, 5));
        produtos.add(new Produto("Mouse", 80.0, 10));
        produtos.add(new Produto("Monitor", 900.0, 2));

        model.addAttribute("produtos", produtos);

        return "produtos";
    }
}