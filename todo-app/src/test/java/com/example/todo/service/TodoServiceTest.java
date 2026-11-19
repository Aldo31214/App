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

    @Test
    void crearRechazaDescripcionNulaYMayorA500() {
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> service.crear(user, null)),
            () -> assertThrows(IllegalArgumentException.class, () -> service.crear(user, "x".repeat(501)))
        );
        verifyNoInteractions(repository);
    }

    @Test
    void editarRechazaDescripcionInvalidaAntesDeConsultar() {
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> service.editar(1L, 7L, null)),
            () -> assertThrows(IllegalArgumentException.class, () -> service.editar(1L, 7L, "  ")),
            () -> assertThrows(IllegalArgumentException.class, () -> service.editar(1L, 7L, "x".repeat(501)))
        );
        verifyNoInteractions(repository);
    }

    @Test
    void operacionesPropietariasRechazanIdsNulos() {
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> service.editar(null, 7L, "válida")),
            () -> assertThrows(IllegalArgumentException.class, () -> service.editar(1L, null, "válida")),
            () -> assertThrows(IllegalArgumentException.class, () -> service.marcarAtendida(null, 7L)),
            () -> assertThrows(IllegalArgumentException.class, () -> service.marcarAtendida(1L, null)),
            () -> assertThrows(IllegalArgumentException.class, () -> service.marcarPendiente(null, 7L)),
            () -> assertThrows(IllegalArgumentException.class, () -> service.marcarPendiente(1L, null)),
            () -> assertThrows(IllegalArgumentException.class, () -> service.eliminar(null, 7L)),
            () -> assertThrows(IllegalArgumentException.class, () -> service.eliminar(1L, null))
        );
        verifyNoInteractions(repository);
    }

    @Test
    void operacionesPropietariasRechazanTodoNoEncontrada() {
        when(repository.findOwned(99L, 7L)).thenReturn(null);
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> service.editar(99L, 7L, "válida")),
            () -> assertThrows(IllegalArgumentException.class, () -> service.marcarAtendida(99L, 7L)),
            () -> assertThrows(IllegalArgumentException.class, () -> service.marcarPendiente(99L, 7L)),
            () -> assertThrows(IllegalArgumentException.class, () -> service.eliminar(99L, 7L))
        );
    }

    @Test
    void marcarAtendidaNoGuardaSiYaEstabaAtendida() {
        Todo todo = Todo.builder().id(11L).usuario(user).estado(TodoStatus.ATENDIDA).build();
        when(repository.findOwned(11L, 7L)).thenReturn(todo);
        service.marcarAtendida(11L, 7L);
        verify(repository, never()).save(any());
    }

    @Test
    void marcarPendienteNoGuardaSiYaEstabaPendiente() {
        Todo todo = Todo.builder().id(11L).usuario(user).estado(TodoStatus.PENDIENTE).build();
        when(repository.findOwned(11L, 7L)).thenReturn(todo);
        service.marcarPendiente(11L, 7L);
        verify(repository, never()).save(any());
    }
}
