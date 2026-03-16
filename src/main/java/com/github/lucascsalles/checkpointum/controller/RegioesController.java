package com.github.lucascsalles.checkpointum.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/regioes")
public class RegioesController {

    @GetMapping("/americadosul")
    public String americaDoSul(){
        return ("Idiomas falados: Portugues e Espanhol");
    }
}
