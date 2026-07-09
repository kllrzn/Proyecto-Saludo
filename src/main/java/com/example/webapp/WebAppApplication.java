package com.example.webapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Punto de entrada de la aplicacion.
 * Al ejecutarla, levanta un servidor web embebido (Tomcat)
 * y la aplicacion queda disponible en http://localhost:8080
 */
@SpringBootApplication
public class WebAppApplication {

    public static void main(String[] args) {
        SpringApplication.run(WebAppApplication.class, args);
        System.out.println("=======================================");
        System.out.println(" Aplicacion iniciada correctamente");
        System.out.println(" Abrila en tu navegador: http://localhost:8080");
        System.out.println("=======================================");
    }
}
