package com.example.todo.repository;

import com.example.todo.entity.Todo;
import com.example.todo.entity.TodoStatus;
import jakarta.persistence.EntityManager;
import jakarta.persistence.TypedQuery;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import java.util.List;
import java.util.stream.Stream;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class TodoRepositoryTest {
    @Mock EntityManager em;
    @Mock TypedQuery<Todo> query;
    @InjectMocks TodoRepository repository;

    //@BeforeEach void setup() {
    //    when(em.createQuery(anyString(), eq(Todo.class))).thenReturn(query);
    //    when(query.setParameter(anyString(), any())).thenReturn(query);
    //}

    @Test void findByUserAndStatusReturnsResults() {
        List<Todo> expected = List.of(new Todo());
        when(em.createQuery(anyString(), eq(Todo.class))).thenReturn(query);
        when(query.setParameter(anyString(), any())).thenReturn(query);
        when(query.getResultList()).thenReturn(expected);
        assertSame(expected, repository.findByUserAndStatus(2L, TodoStatus.PENDIENTE));
        verify(query).setParameter("userId", 2L);
        verify(query).setParameter("estado", TodoStatus.PENDIENTE);
    }

    @Test void findOwnedReturnsFirstResult() {
        Todo expected = new Todo();
        when(em.createQuery(anyString(), eq(Todo.class))).thenReturn(query);
        when(query.setParameter(anyString(), any())).thenReturn(query);
        when(query.getResultStream()).thenReturn(Stream.of(expected));
        assertSame(expected, repository.findOwned(3L, 2L));
    }

    @Test void findOwnedReturnsNullWhenNoResult() {
        when(em.createQuery(anyString(), eq(Todo.class))).thenReturn(query);
        when(query.setParameter(anyString(), any())).thenReturn(query);
        when(query.getResultStream()).thenReturn(Stream.empty());
        assertNull(repository.findOwned(3L, 2L));
    }

    @Test void savePersistsNewTodo() {
        Todo todo = new Todo();
        assertSame(todo, repository.save(todo));
        verify(em).persist(todo);
        verify(em, never()).merge(any());
    }

    @Test void saveMergesExistingTodo() {
        Todo todo = Todo.builder().id(9L).build();
        when(em.merge(todo)).thenReturn(todo);
        assertSame(todo, repository.save(todo));
        verify(em).merge(todo);
    }

    @Test void deleteRemovesManagedTodo() {
        Todo todo = new Todo();
        when(em.contains(todo)).thenReturn(true);
        repository.delete(todo);
        verify(em).remove(todo);
        verify(em, never()).merge(any());
    }

    @Test void deleteMergesDetachedTodoBeforeRemoving() {
        Todo todo = new Todo();
        Todo managed = new Todo();
        when(em.contains(todo)).thenReturn(false);
        when(em.merge(todo)).thenReturn(managed);
        repository.delete(todo);
        verify(em).remove(managed);
    }
}
