package com.example.todo.web;

import com.example.todo.entity.Todo;
import com.example.todo.service.TodoService;
import jakarta.annotation.PostConstruct;
import jakarta.faces.view.ViewScoped;
import jakarta.faces.event.AjaxBehaviorEvent;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import lombok.extern.slf4j.Slf4j;

import java.io.Serializable;
import java.util.List;
import java.util.HashMap;
import java.util.Map;

@Named
@ViewScoped
@Slf4j
public class TodoController implements Serializable {
    private String nuevaDescripcion;
    private Long editandoId;
    private String descripcionEdicion;
    private List<Todo> pendientes;
    private List<Todo> atendidas;
    private final Map<Long, Boolean> checks = new HashMap<>();

    @Inject TodoService todoService;
    @Inject SessionController sessionController;

    @PostConstruct
    public void init() {
        if (sessionController.isAuthenticated()) refresh();
    }

    public void refresh() {
        Long userId = sessionController.getCurrentUser().getId();
        pendientes = todoService.pendientes(userId);
        atendidas = todoService.atendidas(userId);
        checks.clear();
        pendientes.forEach(t -> checks.put(t.getId(), false));
        atendidas.forEach(t -> checks.put(t.getId(), true));
    }

    public void agregar() {
        try {
            todoService.crear(currentUser(), nuevaDescripcion);
            nuevaDescripcion = "";
            refresh();
        } catch (IllegalArgumentException e) {
            log.warn("No se pudo crear TODO: {}", e.getMessage());
        }
    }

    public void iniciarEdicion(Todo todo) {
        editandoId = todo.getId();
        descripcionEdicion = todo.getDescripcion();
    }

    public void cancelarEdicion() {
        editandoId = null;
        descripcionEdicion = null;
    }

    public void guardarEdicion() {
        try {
            todoService.editar(editandoId, currentUser().getId(), descripcionEdicion);
            cancelarEdicion();
            refresh();
        } catch (IllegalArgumentException e) {
            log.warn("No se pudo editar TODO: {}", e.getMessage());
        }
    }

    public void atender(AjaxBehaviorEvent event) {
        Todo todo = (Todo) event.getComponent().getAttributes().get("todo");
        todoService.marcarAtendida(todo.getId(), currentUser().getId());
        refresh();
    }

    public void reabrir(AjaxBehaviorEvent event) {
        Todo todo = (Todo) event.getComponent().getAttributes().get("todo");
        todoService.marcarPendiente(todo.getId(), currentUser().getId());
        refresh();
    }

    public void eliminar(Todo todo) {
        todoService.eliminar(todo.getId(), currentUser().getId());
        refresh();
    }

    private com.example.todo.entity.User currentUser() {
        SessionUser su = sessionController.getCurrentUser();
        return com.example.todo.entity.User.builder().id(su.getId()).username(su.getUsername()).nombre(su.getNombre()).build();
    }

    public String getNuevaDescripcion() { return nuevaDescripcion; }
    public void setNuevaDescripcion(String nuevaDescripcion) { this.nuevaDescripcion = nuevaDescripcion; }
    public Long getEditandoId() { return editandoId; }
    public String getDescripcionEdicion() { return descripcionEdicion; }
    public void setDescripcionEdicion(String descripcionEdicion) { this.descripcionEdicion = descripcionEdicion; }
    public List<Todo> getPendientes() { return pendientes; }
    public List<Todo> getAtendidas() { return atendidas; }
    public Map<Long, Boolean> getChecks() { return checks; }
}
