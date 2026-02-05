package com.yuvansh.testing.playground.utils;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class TaskValidatorTest {

    private final TaskValidator validator = new TaskValidator();

    @Test
    void shouldReturnTrueForValidTask() {
        // 1. Arrange (Setup data)
        String task = "Complete Java Project";

        // 2. Act (Call the method)
        boolean result = validator.isValidTask(task);

        // 3. Assert (Verify the result)
        // I expect TRUE because the task is long enough
        Assertions.assertTrue(result);
    }

    @Test
    void shouldReturnFalseForEmptyTask() {
        // Arrange
        String task = "";

        // Act
        boolean result = validator.isValidTask(task);

        // Assert
        // I expect FALSE because it's empty
        Assertions.assertFalse(result);
    }

    @Test
    void shouldReturnFalseForShortTask() {
        // Arrange
        String task = "Hi"; // Too short (less than 5 chars)

        // Act & Assert
        Assertions.assertFalse(validator.isValidTask(task));
    }
}