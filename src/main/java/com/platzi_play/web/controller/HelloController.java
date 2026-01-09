package com.platzi_play.web.controller;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final String platform;

    public HelloController(@Value("${spring.application.name}") String platform){
        this.platform = platform;
    }

    @GetMapping("/hello")
    public String hello(){
        return "¡Bienvenido a " + platform + "! Tu plataforma de gestión de películas 🎬";
    }
}
