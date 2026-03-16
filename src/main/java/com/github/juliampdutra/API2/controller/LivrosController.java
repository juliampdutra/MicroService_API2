package com.github.juliampdutra.API2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping()

public class LivrosController {
    @GetMapping("livros")
    public String getLivros(){
        return "Harry Potter, A Empregada, Capitão de Areia";
    }

    @GetMapping("categorias")
    public String getCategoria(){
        return "Ficção, Suspense, Romance";
    }
}
