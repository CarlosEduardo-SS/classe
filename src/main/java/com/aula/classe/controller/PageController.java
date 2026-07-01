package com.aula.classe.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.aula.classe.model.Aluno;

@Controller
public class PageController {

    private List<Aluno> alunos = new ArrayList<>();

    @GetMapping("/alunos")
    public String listar(Model model) {
        model.addAttribute("alunos", alunos);

        return "alunos";
    }

    @GetMapping("/alunos/novo")
    public String formulario() {
        
        return "formulario-alunos";
    }

    @PostMapping("/alunos")
    public String cadastrar(@RequestParam String nome,
                            @RequestParam int idade,
                            @RequestParam double nota,
                            Model model) {
                                    
        Aluno aluno = new Aluno(nome, idade, nota);

        alunos.add(aluno);
                        
        return "redirect:/alunos";
    }
}