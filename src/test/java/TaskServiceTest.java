package ru.college.ci;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TaskServiceTest {

    @Test
    void shouldAddAndCountTasks() {
        TaskService service = new TaskService();
        service.addTask("Изучить CI/CD");
        service.addTask("Проверить сборку");

        assertEquals(2, service.getTaskCount());
        assertTrue(service.getAllTasks().contains("Изучить CI/CD"));
    }

    @Test
    void shouldRemoveExistingTask() {
        TaskService service = new TaskService();
        service.addTask("Временная задача");

        assertTrue(service.removeTask("Временная задача"));
        assertEquals(0, service.getTaskCount());
    }

    @Test
    void shouldThrowExceptionWhenTaskIsBlank() {
        TaskService service = new TaskService();
        assertThrows(IllegalArgumentException.class, () -> service.addTask("   "));
    }
}