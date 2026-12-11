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
        return register(username, nombre, rawPassword, "COMPRADOR");
    }

    @Transactional
    public User register(String username, String nombre, String rawPassword, String rol) {

        String normalized = username == null
                ? ""
                : username.trim().toLowerCase();

        String normalizedRol = (rol == null || rol.isBlank())
                ? "COMPRADOR"
                : rol.trim().toUpperCase();

        if (!"COMPRADOR".equals(normalizedRol) && !"VENDEDOR".equals(normalizedRol)) {
            throw new IllegalArgumentException("Tipo de cuenta inválido.");
        }

        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("Ingrese su nombre.");
        }

        if (normalized.isBlank()) {
            throw new IllegalArgumentException("Ingrese un nombre de usuario.");
        }

        if (rawPassword == null || rawPassword.isBlank()) {
            throw new IllegalArgumentException("Ingrese una contraseña.");
        }

        if (rawPassword.length() < 8) {
            throw new IllegalArgumentException("Ingrese una contraseña mayor o igual a 8 caracteres.");
        }

        if (userRepository.findByUsername(normalized).isPresent()) {
            throw new IllegalArgumentException("El usuario ya existe.");
        }

        User user = User.builder()
                .username(normalized)
                .nombre(nombre.trim())
                .passwordHash(passwordService.hash(rawPassword))
                .rol(normalizedRol)
                .build();

        userRepository.save(user);

        log.info("Usuario registrado: {} con rol {}", normalized, normalizedRol);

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