package com.yuvansh.testing.playground.task;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.web.server.LocalServerPort;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

// 1. Starts the full Spring Boot App on a random port
@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT)
public class TaskIntegrationTest {

    @LocalServerPort
    private int port;

    @BeforeEach
    void setUp() {
        // Tells RestAssured which port to listen to
        RestAssured.port = port;
    }

    @Test
    void shouldCreateAndFetchTask() {
        // 1. Defining the Task i want to send
        Task task = Task.builder()
                .description("Integration Testing with RestAssured")
                .isCompleted(false)
                .build();

        // 2. Sending a POST request to create the task
        given()
                .contentType(ContentType.JSON)
                .body(task)
                .when()
                .post("/api/tasks") // The Endpoint
                .then()
                .statusCode(201) // Expect "Created" status
                .body("description", equalTo("Integration Testing with RestAssured"));
    }
}