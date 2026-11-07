package com.example.todo.service;

import com.example.todo.entity.Todo;
import com.example.todo.entity.TodoStatus;
import com.example.todo.entity.User;
import com.example.todo.repository.TodoRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TodoServiceTest {
    @Mock TodoRepository repository;
    @InjectMocks TodoService service;
    private User user;

    @BeforeEach
    void setUp() {
        user = User.builder().id(7L).username("jcs").build();
    }

    @Test
    void crearGeneraTodoPendiente() {
        when(repository.save(any(Todo.class))).thenAnswer(inv -> {
            Todo t = inv.getArgument(0);
            t.setId(11L);
            return t;
        });

        Todo result = service.crear(user, " Comprar café ");

        assertEquals("Comprar café", result.getDescripcion());
        assertEquals(TodoStatus.PENDIENTE, result.getEstado());
        assertSame(user, result.getUsuario());
    }

    @Test
    void crearRechazaDescripcionVacia() {
        assertThrows(IllegalArgumentException.class, () -> service.crear(user, "   "));
        verifyNoInteractions(repository);
    }

    @Test
    void editarSoloActuaSobreTodoPropietaria() {
        Todo todo = Todo.builder().id(11L).usuario(user).descripcion("Vieja").estado(TodoStatus.PENDIENTE).build();
        when(repository.findOwned(11L, 7L)).thenReturn(todo);

        service.editar(11L, 7L, "Nueva");

        assertEquals("Nueva", todo.getDescripcion());
        verify(repository).save(todo);
    }

    @Test
    void marcarAtendidaRegistraFecha() {
        Todo todo = Todo.builder().id(11L).usuario(user).descripcion("Tarea").estado(TodoStatus.PENDIENTE).build();
        when(repository.findOwned(11L, 7L)).thenReturn(todo);

        service.marcarAtendida(11L, 7L);

        assertEquals(TodoStatus.ATENDIDA, todo.getEstado());
        assertNotNull(todo.getFechaAtencion());
        verify(repository).save(todo);
    }

    @Test
    void marcarPendienteLimpiaFecha() {
        Todo todo = Todo.builder().id(11L).usuario(user).descripcion("Tarea").estado(TodoStatus.ATENDIDA).build();
        todo.setFechaAtencion(java.time.LocalDateTime.now());
        when(repository.findOwned(11L, 7L)).thenReturn(todo);

        service.marcarPendiente(11L, 7L);

        assertEquals(TodoStatus.PENDIENTE, todo.getEstado());
        assertNull(todo.getFechaAtencion());
    }

    @Test
    void eliminarRequiereTodoPropietaria() {
        Todo todo = Todo.builder().id(11L).usuario(user).descripcion("Tarea").estado(TodoStatus.PENDIENTE).build();
        when(repository.findOwned(11L, 7L)).thenReturn(todo);

        service.eliminar(11L, 7L);

        verify(repository).delete(todo);
    }

    @Test
    void consultarPendientesYAtendidasDeleganAlRepositorio() {
        when(repository.findByUserAndStatus(7L, TodoStatus.PENDIENTE)).thenReturn(List.of());
        when(repository.findByUserAndStatus(7L, TodoStatus.ATENDIDA)).thenReturn(List.of());

        assertTrue(service.pendientes(7L).isEmpty());
        assertTrue(service.atendidas(7L).isEmpty());
    }
}
