package com.example.todo.web;

import com.example.todo.entity.Todo;
import com.example.todo.entity.TodoStatus;
import com.example.todo.service.TodoService;
import jakarta.faces.component.UIComponent;
import jakarta.faces.event.AjaxBehaviorEvent;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Map;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class TodoControllerTest {
    private static void inject(Object target, String field, Object value) throws Exception {
        var f = target.getClass().getDeclaredField(field);
        f.setAccessible(true); f.set(target, value);
    }

    private static TodoController controller(TodoService service, SessionController session) throws Exception {
        TodoController c = new TodoController();
        inject(c, "todoService", service); inject(c, "sessionController", session);
        return c;
    }

    private static void mockLists(TodoService service) {
        when(service.pendientes(5L)).thenReturn(List.of(
                Todo.builder().id(1L).descripcion("P").estado(TodoStatus.PENDIENTE).build()));
        when(service.atendidas(5L)).thenReturn(List.of(
                Todo.builder().id(2L).descripcion("A").estado(TodoStatus.ATENDIDA).build()));
    }

    private static AjaxBehaviorEvent eventWithTodo(Todo todo) {
        AjaxBehaviorEvent event = mock(AjaxBehaviorEvent.class);
        UIComponent component = mock(UIComponent.class);
        when(event.getComponent()).thenReturn(component);
        when(component.getAttributes()).thenReturn(new java.util.HashMap<>(Map.of("todo", todo)));
        return event;
    }

    @Test void initDoesNotRefreshWhenAnonymous() throws Exception {
        TodoService service = mock(TodoService.class);
        TodoController c = controller(service, new SessionController());
        c.init();
        verifyNoInteractions(service);
    }

    @Test void initRefreshesForAuthenticatedUserAndBuildsChecks() throws Exception {
        TodoService service = mock(TodoService.class);
        SessionController session = new SessionController();
        session.login(new SessionUser(5L, "u", "User"));
        mockLists(service);
        TodoController c = controller(service, session);
        c.init();
        assertEquals(1, c.getPendientes().size());
        assertEquals(1, c.getAtendidas().size());
        assertEquals(false, c.getChecks().get(1L));
        assertEquals(true, c.getChecks().get(2L));
    }

    @Test void agregarCreatesAndRefreshes() throws Exception {
        TodoService service = mock(TodoService.class);
        SessionController session = new SessionController();
        session.login(new SessionUser(5L, "u", "User"));
        mockLists(service);
        TodoController c = controller(service, session);
        c.setNuevaDescripcion("Nueva");
        c.agregar();
        verify(service).crear(argThat(u -> u.getId().equals(5L)), eq("Nueva"));
        assertEquals("", c.getNuevaDescripcion());
    }

    @Test void agregarHandlesValidationError() throws Exception {
        TodoService service = mock(TodoService.class);
        SessionController session = new SessionController();
        session.login(new SessionUser(5L, "u", "User"));
        doThrow(new IllegalArgumentException()).when(service).crear(any(), any());
        TodoController c = controller(service, session);
        c.setNuevaDescripcion("");
        assertDoesNotThrow(c::agregar);
    }

    @Test void editLifecycleAndSave() throws Exception {
        TodoService service = mock(TodoService.class);
        SessionController session = new SessionController();
        session.login(new SessionUser(5L, "u", "User"));
        mockLists(service);
        TodoController c = controller(service, session);
        Todo todo = Todo.builder().id(8L).descripcion("Original").build();
        c.iniciarEdicion(todo);
        assertEquals(8L, c.getEditandoId());
        assertEquals("Original", c.getDescripcionEdicion());
        c.setDescripcionEdicion("Modificada");
        c.guardarEdicion();
        verify(service).editar(8L, 5L, "Modificada");
        assertNull(c.getEditandoId());
        assertNull(c.getDescripcionEdicion());
        c.iniciarEdicion(todo); c.cancelarEdicion();
        assertNull(c.getEditandoId());
    }

    @Test void guardarEdicionHandlesValidationError() throws Exception {
        TodoService service = mock(TodoService.class);
        SessionController session = new SessionController();
        session.login(new SessionUser(5L, "u", "User"));
        doThrow(new IllegalArgumentException()).when(service).editar(any(), any(), any());
        TodoController c = controller(service, session);
        c.iniciarEdicion(Todo.builder().id(8L).build());
        c.guardarEdicion();
        assertEquals(8L, c.getEditandoId());
    }

    @Test void atenderReabrirAndEliminarDelegateAndRefresh() throws Exception {
        TodoService service = mock(TodoService.class);
        SessionController session = new SessionController();
        session.login(new SessionUser(5L, "u", "User"));
        mockLists(service);
        TodoController c = controller(service, session);
        Todo todo = Todo.builder().id(8L).build();
        c.atender(eventWithTodo(todo));
        verify(service).marcarAtendida(8L, 5L);
        c.reabrir(eventWithTodo(todo));
        verify(service).marcarPendiente(8L, 5L);
        c.eliminar(todo);
        verify(service).eliminar(8L, 5L);
    }

    @Test void propertiesExposeControllerState() {
        TodoController c = new TodoController();
        c.setNuevaDescripcion("x"); c.setDescripcionEdicion("y");
        assertEquals("x", c.getNuevaDescripcion());
        assertEquals("y", c.getDescripcionEdicion());
        assertNull(c.getPendientes());
        assertNull(c.getAtendidas());
        assertNotNull(c.getChecks());
    }
}
