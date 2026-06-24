package com.aula.classe.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;


import com.aula.classe.model.Aluno;

@Controller
public class PageController {

    @GetMapping("/aluno")
    public String aluno() {
        return "aluno";
    }

    @PostMapping("/resultado")
    public String resultado(@RequestParam String nome,
                            @RequestParam int idade,
                            @RequestParam double nota,
                            Model model) {
        Aluno aluno = new Aluno(nome, idade, nota);

        model.addAttribute("aluno", aluno);

        return "resultado";
    }
}
