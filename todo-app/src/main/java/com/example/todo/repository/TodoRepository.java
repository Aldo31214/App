package com.example.todo.repository;

import com.example.todo.entity.Todo;
import com.example.todo.entity.TodoStatus;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

import java.util.List;

@ApplicationScoped
public class TodoRepository {
    @PersistenceContext(unitName = "todoPU")
    private EntityManager em;

    public List<Todo> findByUserAndStatus(Long userId, TodoStatus status) {
        return em.createQuery("select t from Todo t where t.usuario.id = :userId and t.estado = :estado order by t.fechaCreacion desc", Todo.class)
                .setParameter("userId", userId)
                .setParameter("estado", status)
                .getResultList();
    }

    public Todo findOwned(Long todoId, Long userId) {
        return em.createQuery("select t from Todo t where t.id = :todoId and t.usuario.id = :userId", Todo.class)
                .setParameter("todoId", todoId)
                .setParameter("userId", userId)
                .getResultStream().findFirst().orElse(null);
    }

    public Todo save(Todo todo) {
        if (todo.getId() == null) {
            em.persist(todo);
            return todo;
        }
        return em.merge(todo);
    }

    public void delete(Todo todo) {
        em.remove(em.contains(todo) ? todo : em.merge(todo));
    }
}
