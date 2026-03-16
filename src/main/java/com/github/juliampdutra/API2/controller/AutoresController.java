package com.github.juliampdutra.API2.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping()

public class AutoresController {
    @GetMapping("autores")
    public String getAutores(){
        return "JK Rowling, Freida McFadden, Jorge Amado";
    }
}
