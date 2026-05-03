package com.platzi.plataformapeliculas.web.controllers;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    private String platformName;

    public HelloController(@Value("${spring.application.name}") String platformName) {
        this.platformName = platformName;
    }

    @GetMapping("/")
    public String root(){
        return "Hello World from " + this.platformName;
    }
}
