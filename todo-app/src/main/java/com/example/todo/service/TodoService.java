package com.example.todo.service;

import com.example.todo.entity.Todo;
import com.example.todo.entity.TodoStatus;
import com.example.todo.entity.User;
import com.example.todo.repository.TodoRepository;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import lombok.extern.slf4j.Slf4j;

import java.time.LocalDateTime;
import java.util.List;

@ApplicationScoped
@Slf4j
public class TodoService {

    @Inject
    private TodoRepository todoRepository;

    public TodoService() {
        // Constructor requerido para la creación del proxy CDI.
    }

    public List<Todo> pendientes(Long userId) {
        return todoRepository.findByUserAndStatus(
                userId,
                TodoStatus.PENDIENTE
        );
    }

    public List<Todo> atendidas(Long userId) {
        return todoRepository.findByUserAndStatus(
                userId,
                TodoStatus.ATENDIDA
        );
    }

    @Transactional
    public Todo crear(User user, String descripcion) {

        validateDescription(descripcion);

        Todo todo = Todo.builder()
                .usuario(user)
                .descripcion(descripcion.trim())
                .estado(TodoStatus.PENDIENTE)
                .build();

        todoRepository.save(todo);

        log.info(
                "TODO creada. userId={}, todoId={}",
                user.getId(),
                todo.getId()
        );

        return todo;
    }

    @Transactional
    public void editar(Long todoId, Long userId, String descripcion) {

        validateDescription(descripcion);

        Todo todo = owned(todoId, userId);

        todo.setDescripcion(descripcion.trim());

        todoRepository.save(todo);

        log.info(
                "TODO editada. userId={}, todoId={}",
                userId,
                todoId
        );
    }

    @Transactional
    public void marcarAtendida(Long todoId, Long userId) {

        Todo todo = owned(todoId, userId);

        if (todo.getEstado() != TodoStatus.ATENDIDA) {

            todo.setEstado(TodoStatus.ATENDIDA);
            todo.setFechaAtencion(LocalDateTime.now());

            todoRepository.save(todo);

            log.info(
                    "TODO atendida. userId={}, todoId={}",
                    userId,
                    todoId
            );
        }
    }

    @Transactional
    public void marcarPendiente(Long todoId, Long userId) {

        Todo todo = owned(todoId, userId);

        if (todo.getEstado() != TodoStatus.PENDIENTE) {

            todo.setEstado(TodoStatus.PENDIENTE);
            todo.setFechaAtencion(null);

            todoRepository.save(todo);

            log.info(
                    "TODO reabierta. userId={}, todoId={}",
                    userId,
                    todoId
            );
        }
    }

    @Transactional
    public void eliminar(Long todoId, Long userId) {

        Todo todo = owned(todoId, userId);

        todoRepository.delete(todo);

        log.info(
                "TODO eliminada. userId={}, todoId={}",
                userId,
                todoId
        );
    }

    private Todo owned(Long todoId, Long userId) {

        if (todoId == null || userId == null) {
            throw new IllegalArgumentException(
                    "Identificador inválido."
            );
        }

        Todo todo = todoRepository.findOwned(todoId, userId);

        if (todo == null) {
            throw new IllegalArgumentException(
                    "TODO no encontrada o no pertenece al usuario."
            );
        }

        return todo;
    }

    private void validateDescription(String descripcion) {

        if (descripcion == null
                || descripcion.isBlank()
                || descripcion.trim().length() > 500) {

            throw new IllegalArgumentException(
                    "La descripción debe contener entre 1 y 500 caracteres."
            );
        }
    }
}
