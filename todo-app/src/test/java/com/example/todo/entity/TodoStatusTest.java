package com.example.todo.entity;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TodoStatusTest {
    @Test void enumContainsBothSupportedStates() {
        assertArrayEquals(new TodoStatus[]{TodoStatus.PENDIENTE, TodoStatus.ATENDIDA},
                TodoStatus.values());
        assertEquals(TodoStatus.PENDIENTE, TodoStatus.valueOf("PENDIENTE"));
        assertEquals(TodoStatus.ATENDIDA, TodoStatus.valueOf("ATENDIDA"));
    }
}
