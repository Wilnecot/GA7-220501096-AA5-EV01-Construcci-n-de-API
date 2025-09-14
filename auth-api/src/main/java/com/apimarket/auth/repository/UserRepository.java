package com.apimarket.auth.repository;

import com.apimarket.auth.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/** Repositorio JPA para User. */
public interface UserRepository extends JpaRepository<User, Long> {
    Optional<User> findByUsername(String username);
    boolean existsByUsername(String username);
}
