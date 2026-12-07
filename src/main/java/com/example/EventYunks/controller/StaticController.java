package com.example.EventYunks.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

/**
 * Sirve la pantalla de registro, que es una plantilla sin datos del modelo
 */
@Controller
public class StaticController {

    @GetMapping({"/registro", "/registro.html"})
    public String registro() {
        return "registro";
    }
}
