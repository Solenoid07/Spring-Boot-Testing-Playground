package com.yuvansh.testing.playground.task;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class) // 1. Enable Mockito
public class TaskServiceTest {

    @Mock
    private TaskRepository taskRepository; // The Fake DB

    @InjectMocks
    private TaskService taskService; // The Real Service for m my testing

    @Test
    void shouldCreateTaskSuccessfully() {
        // Arrange (Prepare the data)
        Task task = Task.builder().description("Learn Mockito").build();

        // Teach the Mock what to do:
        // "When repo.save(task) is called, return the same task"
        when(taskRepository.save(task)).thenReturn(task);

        // Act (Call the real service)
        Task savedTask = taskService.createTask(task);

        // Assert (Check the result)
        assertNotNull(savedTask);
        assertEquals("Learn Mockito", savedTask.getDescription());

        // Verify the repository was actually called 1 time
        verify(taskRepository, times(1)).save(task);
    }

    @Test
    void shouldThrowErrorForEmptyDescription() {
        // Arrange
        Task invalidTask = Task.builder().description("").build();

        // Act & Assert
        // I expect an Exception, so i wrapped the call in assertThrows
        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            taskService.createTask(invalidTask);
        });

        assertEquals("Task description cannot be empty", exception.getMessage());

        // Verifying that it NEVER touched the database (safe!)
        verify(taskRepository, never()).save(any());
    }
}