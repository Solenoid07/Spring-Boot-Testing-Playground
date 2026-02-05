# 🧪 Spring Boot Testing Playground

A focused "sandbox" project designed to master the **Testing Pyramid** in Java Spring Boot. 

The goal of this project is not just to build a Task Manager API, but to demonstrate production-grade testing patterns using **JUnit 5**, **Mockito**, and **RestAssured**.

---

## 🏗️ Project Architecture
This is a simple **Task Manager API** (CRUD operations) built with a 3-layer architecture:
1.  **Controller Layer:** Handles HTTP Requests.
2.  **Service Layer:** Contains Business Logic (Validation).
3.  **Repository Layer:** Communicates with the H2 Database.

## 🛠️ Tech Stack
* **Language:** Java 17
* **Framework:** Spring Boot 3.x
* **Database:** H2 (In-Memory Database)
* **Utilities:** Lombok (Boilerplate reduction)

---

## 🔬 Testing Strategy (The Core)
This project implements three distinct levels of testing:

### 1. Unit Testing 🟢
* **Tools:** `JUnit 5`
* **Focus:** Testing isolated utility logic.
* **Example:** `TaskValidatorTest` verifies that task descriptions meet length requirements without spinning up the Spring Context.

### 2. Service Layer Isolation (Mocking) 🟠
* **Tools:** `Mockito`, `@InjectMocks`, `@Mock`
* **Focus:** Testing business logic without relying on the database.
* **Why:** We mock the `TaskRepository` to ensure our Service tests are fast and deterministic. We verify behavior (e.g., "Did we call save?") rather than just state.

### 3. Integration Testing 🔴
* **Tools:** `RestAssured`, `@SpringBootTest`
* **Focus:** End-to-End API verification.
* **Strategy:** Spins up the full Spring Boot application on a random port and sends real HTTP requests (POST, GET) to ensure the Controller, Service, and Database layers work together correctly.

---

## 🚀 How to Run
You can run the entire test suite using Maven:

```bash
mvn test
