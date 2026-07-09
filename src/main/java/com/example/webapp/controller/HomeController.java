package com.example.webapp.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

/**
 * Controlador principal.
 * Cada metodo representa una "ventana" / vista de la aplicacion,
 * accesible mediante una URL distinta en el navegador.
 */
@Controller
public class HomeController {

    @GetMapping("/")
    public String home(Model model) {
        model.addAttribute("titulo", "Inicio");
        model.addAttribute("fecha",
                LocalDateTime.now().format(DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")));
        return "index"; // renderiza templates/index.html
    }

    @GetMapping("/productos")
    public String productos(Model model) {
        model.addAttribute("titulo", "Productos");
        return "productos"; // renderiza templates/productos.html
    }

    @GetMapping("/contacto")
    public String contacto(Model model) {
        model.addAttribute("titulo", "Contacto");
        return "contacto"; // renderiza templates/contacto.html
    }

    @GetMapping("/saludo")
    public String saludo(@RequestParam(name = "nombre", defaultValue = "amigo") String nombre,
                          Model model) {
        model.addAttribute("titulo", "Saludo");
        model.addAttribute("nombre", nombre);
        return "saludo"; // renderiza templates/saludo.html
    }
}
