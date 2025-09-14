package com.apimarket.auth.controller;

import com.apimarket.auth.dto.AuthRequest;
import com.apimarket.auth.dto.AuthResponse;
import com.apimarket.auth.model.User;
import com.apimarket.auth.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador REST con dos endpoints:
 *  - POST /api/auth/register
 *  - POST /api/auth/login
 */
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    @PostMapping("/register")
    public ResponseEntity<AuthResponse> register(@Valid @RequestBody AuthRequest req) {
        try {
            User u = authService.register(req);
            return ResponseEntity.ok(new AuthResponse(true, "Registro exitoso para: " + u.getUsername()));
        } catch (IllegalArgumentException ex) {
            return ResponseEntity.badRequest().body(new AuthResponse(false, ex.getMessage()));
        }
    }

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@Valid @RequestBody AuthRequest req) {
        boolean ok = authService.login(req);
        if (ok) {
            return ResponseEntity.ok(new AuthResponse(true, "Autenticación satisfactoria."));
        } else {
            return ResponseEntity.status(401).body(new AuthResponse(false, "Error en la autenticación."));
        }
    }
}
