package com.example.todo.entity;

import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class TodoTest {
    @Test void prePersistSetsCreationDateAndDefaultStatus() {
        Todo todo = new Todo();
        todo.prePersist();
        assertNotNull(todo.getFechaCreacion());
        assertEquals(TodoStatus.PENDIENTE, todo.getEstado());
    }

    @Test void prePersistPreservesProvidedValues() {
        LocalDateTime date = LocalDateTime.of(2025, 2, 3, 4, 5);
        Todo todo = Todo.builder().fechaCreacion(date).estado(TodoStatus.ATENDIDA).build();
        todo.prePersist();
        assertEquals(date, todo.getFechaCreacion());
        assertEquals(TodoStatus.ATENDIDA, todo.getEstado());
    }

    @Test void accessorsAndBuilderCoverProperties() {
        User user = new User();
        LocalDateTime created = LocalDateTime.now();
        LocalDateTime attended = created.plusHours(1);
        Todo todo = Todo.builder().id(1L).usuario(user).descripcion("Desc")
                .estado(TodoStatus.PENDIENTE).fechaCreacion(created)
                .fechaAtencion(attended).build();
        assertAll(
            () -> assertEquals(1L, todo.getId()),
            () -> assertSame(user, todo.getUsuario()),
            () -> assertEquals("Desc", todo.getDescripcion()),
            () -> assertEquals(TodoStatus.PENDIENTE, todo.getEstado()),
            () -> assertEquals(created, todo.getFechaCreacion()),
            () -> assertEquals(attended, todo.getFechaAtencion())
        );
        todo.setFechaAtencion(null);
        assertNull(todo.getFechaAtencion());
    }
}
