package com.example.todo.entity;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class UserTest {
    @Test void prePersistSetsDateWhenNull() {
        User user = new User();
        user.prePersist();
        assertNotNull(user.getFechaRegistro());
    }

    @Test void prePersistPreservesExistingDate() {
        LocalDateTime date = LocalDateTime.of(2025, 1, 2, 3, 4);
        User user = User.builder().fechaRegistro(date).build();
        user.prePersist();
        assertEquals(date, user.getFechaRegistro());
    }

    @Test void builderAndAccessorsExposeAllFields() {
        LocalDateTime date = LocalDateTime.now();
        User user = User.builder().id(1L).username("u").passwordHash("h")
                .nombre("Nombre").fechaRegistro(date).build();
        assertAll(
            () -> assertEquals(1L, user.getId()),
            () -> assertEquals("u", user.getUsername()),
            () -> assertEquals("h", user.getPasswordHash()),
            () -> assertEquals("Nombre", user.getNombre()),
            () -> assertEquals(date, user.getFechaRegistro())
        );
        user.setId(2L);
        assertEquals(2L, user.getId());
    }
}
