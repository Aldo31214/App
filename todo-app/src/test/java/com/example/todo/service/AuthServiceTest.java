package com.example.todo.service;

import com.example.todo.entity.User;
import com.example.todo.repository.UserRepository;
import com.example.todo.security.PasswordService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class AuthServiceTest {
    @Mock UserRepository repository;
    @Mock PasswordService passwordService;
    @InjectMocks AuthService service;

    @Test
    void registerNormalizaUsuarioYGuardaHash() {
        when(repository.findByUsername("jcs")).thenReturn(Optional.empty());
        when(passwordService.hash("Secreta123")).thenReturn("bcrypt-hash");
        when(repository.save(any(User.class))).thenAnswer(inv -> {
            User u = inv.getArgument(0);
            u.setId(10L);
            return u;
        });

        User result = service.register(" JCS ", "Juan", "Secreta123");

        assertEquals("jcs", result.getUsername());
        assertEquals("bcrypt-hash", result.getPasswordHash());
        verify(passwordService).hash("Secreta123");
        verify(repository).save(any(User.class));
    }

    @Test
    void registerRechazaUsuarioDuplicado() {
        when(repository.findByUsername("jcs")).thenReturn(Optional.of(User.builder().id(1L).username("jcs").build()));
        assertThrows(IllegalArgumentException.class, () -> service.register("jcs", "Juan", "Secreta123"));
        verify(repository, never()).save(any());
    }

    @Test
    void authenticateDevuelveUsuarioCuandoPasswordEsValida() {
        User user = User.builder().id(1L).username("jcs").passwordHash("hash").build();
        when(repository.findByUsername("jcs")).thenReturn(Optional.of(user));
        when(passwordService.matches("Secreta123", "hash")).thenReturn(true);

        assertTrue(service.authenticate("jcs", "Secreta123").isPresent());
    }

    @Test
    void authenticateFallaConPasswordInvalida() {
        User user = User.builder().id(1L).username("jcs").passwordHash("hash").build();
        when(repository.findByUsername("jcs")).thenReturn(Optional.of(user));
        when(passwordService.matches("No", "hash")).thenReturn(false);

        assertTrue(service.authenticate("jcs", "No").isEmpty());
    }

    @Test
    void registerRechazaDatosInvalidos() {
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> service.register(null, "Nombre", "password1")),
            () -> assertThrows(IllegalArgumentException.class, () -> service.register("   ", "Nombre", "password1")),
            () -> assertThrows(IllegalArgumentException.class, () -> service.register("ana", null, "password1")),
            () -> assertThrows(IllegalArgumentException.class, () -> service.register("ana", "   ", "password1")),
            () -> assertThrows(IllegalArgumentException.class, () -> service.register("ana", "Nombre", null)),
            () -> assertThrows(IllegalArgumentException.class, () -> service.register("ana", "Nombre", "1234567"))
        );

        IllegalArgumentException exCorta = assertThrows(
                IllegalArgumentException.class,
                () -> service.register("ana", "Nombre", "1234567")
        );
        assertEquals("Ingrese una contraseña mayor o igual a 8 caracteres.", exCorta.getMessage());

        verifyNoInteractions(repository, passwordService);
    }

    @Test
    void registerRecortaNombreAntesDeGuardar() {
        when(repository.findByUsername("ana")).thenReturn(Optional.empty());
        when(passwordService.hash("password1")).thenReturn("hash");
        when(repository.save(any(User.class))).thenAnswer(inv -> inv.getArgument(0));
        User result = service.register(" ANA ", " Ana Pérez ", "password1");
        assertEquals("Ana Pérez", result.getNombre());
        assertEquals("ana", result.getUsername());
    }

    @Test
    void authenticateRechazaParametrosNulosSinConsultarRepositorio() {
        assertTrue(service.authenticate(null, "password").isEmpty());
        assertTrue(service.authenticate("ana", null).isEmpty());
        verifyNoInteractions(repository, passwordService);
    }

    @Test
    void authenticateRechazaUsuarioInexistente() {
        when(repository.findByUsername("nadie")).thenReturn(Optional.empty());
        assertTrue(service.authenticate("NADIE", "password").isEmpty());
        verifyNoInteractions(passwordService);
    }
}