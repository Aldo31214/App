package com.example.todo.security;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PasswordServiceTest {
    private final PasswordService service = new PasswordService();

    @Test
    void hashDebeSerDistintoAlTextoYVerificarCorrectamente() {
        String raw = "Secreta123!";
        String hash = service.hash(raw);

        assertNotEquals(raw, hash);
        assertTrue(service.matches(raw, hash));
        assertFalse(service.matches("incorrecta", hash));
    }

    @Test
    void matchesDebeRechazarNulos() {
        assertFalse(service.matches(null, null));
        assertFalse(service.matches("x", null));
    }
}
