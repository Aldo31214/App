package com.example.todo.service;

import com.example.todo.entity.User;
import com.example.todo.repository.UserRepository;
import com.example.todo.security.PasswordService;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import lombok.extern.slf4j.Slf4j;

import java.util.Optional;

@ApplicationScoped
@Slf4j
public class AuthService {

    @Inject
    private UserRepository userRepository;

    @Inject
    private PasswordService passwordService;

    public AuthService() {
        // Constructor requerido para la creación del proxy CDI.
    }
    

    @Transactional
    public User register(String username, String nombre, String rawPassword) {

        String normalized = username == null
                ? ""
                : username.trim().toLowerCase();

        if (normalized.isBlank()
                || nombre == null
                || nombre.isBlank()
                || rawPassword == null
                || rawPassword.length() < 8) {

            throw new IllegalArgumentException("Datos de registro inválidos.");
        }

        if (userRepository.findByUsername(normalized).isPresent()) {
            throw new IllegalArgumentException("El usuario ya existe.");
        }

        User user = User.builder()
                .username(normalized)
                .nombre(nombre.trim())
                .passwordHash(passwordService.hash(rawPassword))
                .build();

        userRepository.save(user);

        log.info("Usuario registrado: {}", normalized);

        return user;
    }

    public Optional<User> authenticate(String username, String rawPassword) {

        if (username == null || rawPassword == null) {
            return Optional.empty();
        }

        Optional<User> user = userRepository.findByUsername(
                username.trim().toLowerCase()
        );

        if (user.isPresent()
                && passwordService.matches(
                        rawPassword,
                        user.get().getPasswordHash()
                )) {

            log.info(
                    "Autenticación exitosa para usuario: {}",
                    user.get().getUsername()
            );

            return user;
        }

        log.warn("Autenticación fallida para usuario: {}", username);

        return Optional.empty();
    }
}
