package com.apimarket.auth.service;

import com.apimarket.auth.dto.AuthRequest;
import com.apimarket.auth.model.User;
import com.apimarket.auth.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.Optional;

/**
 * Servicio de autenticación con registro y login usando BCrypt.
 * No emite tokens (JWT), solo verifica credenciales como pide la evidencia.
 */
@Service
@Transactional
public class AuthService {

    private final UserRepository userRepo;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    public AuthService(UserRepository userRepo) {
        this.userRepo = userRepo;
    }

    /** Registrar nuevo usuario si no existe, guardando el hash seguro. */
    public User register(AuthRequest req) {
        if (userRepo.existsByUsername(req.getUsername())) {
            throw new IllegalArgumentException("El usuario ya existe");
        }
        User u = new User();
        u.setUsername(req.getUsername());
        u.setPasswordHash(passwordEncoder.encode(req.getPassword())); // Hash seguro
        return userRepo.save(u);
    }

    /** Validar credenciales. Retorna true si el password coincide con el hash. */
    public boolean login(AuthRequest req) {
        Optional<User> opt = userRepo.findByUsername(req.getUsername());
        return opt.isPresent() && passwordEncoder.matches(req.getPassword(), opt.get().getPasswordHash());
    }
}
