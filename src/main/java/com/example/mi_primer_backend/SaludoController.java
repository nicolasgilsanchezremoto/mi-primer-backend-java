package com.example.mi_primer_backend;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SaludoController {

    @GetMapping("/hola")
    public String saludar(@RequestParam(value = "usuario", defaultValue = "Invitado") String usuario) {
        return "<h1>¡Servidor Java Activo!</h1><p>Hola " + usuario + ", el backend está funcionando.</p>";
    }
}