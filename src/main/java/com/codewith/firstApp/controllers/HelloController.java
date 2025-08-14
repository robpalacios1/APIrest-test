package com.codewith.firstApp.controllers;

// 1. Importa la anotación GetMapping
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    // 2. Añade la anotación para mapear la URL
    @GetMapping("/")
    public String Hello() {
        return "Hello, World!";
    }
}
