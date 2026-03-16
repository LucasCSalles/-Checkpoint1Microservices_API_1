package com.github.lucascsalles.checkpointum.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/idiomas")
public class IdiomasController {

    @GetMapping("/espanhol")
    public String espanhol(){
        return "Hola Antonio Carlos";
    }
    @GetMapping("/portugues")
    public String portugues(){
        return "Olá Antonio Carlos";
    }
    
}
