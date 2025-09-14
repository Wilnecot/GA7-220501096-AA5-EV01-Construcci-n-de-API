package com.apimarket.auth;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Aplicación Spring Boot para EV01: servicio de registro y login.
 * BD H2 en memoria para facilitar las pruebas.
 */
@SpringBootApplication
public class AuthApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(AuthApiApplication.class, args);
    }
}
