# Student Management REST API

DecodeLabs Full Stack Internship **Project 2 – Backend API Development**.

A RESTful Student Management API built with **Java 17** and **Spring Boot 3.4.5** using a layered architecture (`Controller → Service → Repository → Model`) and an in-memory data store so it runs immediately without external database setup.

---

## Features

- Full CRUD operations for student records (`GET`, `POST`, `PUT`, `DELETE`)
- Input validation using **Jakarta Bean Validation** (`@NotBlank`, `@Size`, `@Email`, `@Pattern`)
- Uniqueness checks for `registerNumber` and `email` on both creation and updates
- Centralized error handling via `@RestControllerAdvice` (`GlobalExceptionHandler`)
- Consistent JSON response wrapper (`ApiResponse<T>`) with `success`, `message`, `data`, and `timestamp`
- Thread-safe in-memory repository (`ConcurrentHashMap`) pre-seeded with 3 sample students
- Automated integration tests using `MockMvc` and JUnit 5

---

## Technologies Used

- **Language:** Java 17
- **Framework:** Spring Boot 3.4.5 (`spring-boot-starter-web`, `spring-boot-starter-validation`)
- **Build Tool:** Maven (via Maven Wrapper `mvnw` / `mvnw.cmd`)
- **Testing:** Spring Boot Test (`spring-boot-starter-test`, JUnit 5, `MockMvc`)
- **API Client:** Postman / PowerShell

---

## Prerequisites

- **Java JDK 17** (`java -version` should show `17.x`)
- **Git** (for version control)
- **Postman** (optional, for manual API testing)

> You do **not** need to install Maven separately—the included Maven Wrapper (`mvnw.cmd` on Windows, `./mvnw` on macOS/Linux) downloads and runs the configured Maven version automatically.

---

## Installation & Setup

1. Clone or open the repository:
   ```powershell
   git clone https://github.com/Rahesh-2007/Decode-Labs-Project-2.git
   cd Decode-Labs-Project-2
   ```
2. Verify Java 17 is active:
   ```powershell
   java -version
   ```

---

## How to Run

Start the Spring Boot application on `http://localhost:8080`:

```powershell
# Windows (PowerShell / CMD)
.\mvnw.cmd spring-boot:run
```

```bash
# macOS / Linux
./mvnw spring-boot:run
```

On startup, `InMemoryStudentRepository` seeds 3 sample students with IDs `1`, `2`, and `3`.

---

## Project Folder Structure

```text
Decode-Labs-Project-2/
├── .mvn/wrapper/
│   └── maven-wrapper.properties
├── screenshots/                     # PowerShell API & Maven test verification screenshots
├── src/
│   ├── main/
│   │   ├── java/com/student/api/
│   │   │   ├── StudentApiApplication.java
│   │   │   ├── controller/
│   │   │   │   └── StudentController.java
│   │   │   ├── service/
│   │   │   │   ├── StudentService.java
│   │   │   │   └── StudentServiceImpl.java
│   │   │   ├── repository/
│   │   │   │   ├── StudentRepository.java
│   │   │   │   └── InMemoryStudentRepository.java
│   │   │   ├── model/
│   │   │   │   ├── Student.java
│   │   │   │   └── ApiResponse.java
│   │   │   └── exception/
│   │   │       ├── ResourceNotFoundException.java
│   │   │       ├── DuplicateResourceException.java
│   │   │       └── GlobalExceptionHandler.java
│   │   └── resources/
│   │       ├── application.properties
│   │       ├── static/
│   │       └── templates/
│   └── test/
│       └── java/com/student/api/
│           ├── StudentApiApplicationTests.java
│           └── StudentControllerTest.java
├── .gitignore
├── mvnw
├── mvnw.cmd
├── pom.xml
└── README.md
```

---

## API Endpoints

Base URL: `http://localhost:8080/api/students`

| Method | Endpoint | Description | Success Status |
| --- | --- | --- | --- |
| `GET` | `/api/students` | Retrieve all students | `200 OK` |
| `GET` | `/api/students/{id}` | Retrieve a student by ID | `200 OK` |
| `POST` | `/api/students` | Register a new student | `201 Created` |
| `PUT` | `/api/students/{id}` | Update an existing student | `200 OK` |
| `DELETE` | `/api/students/{id}` | Delete a student by ID | `200 OK` |

### 1. `GET /api/students`
**Response (`200 OK`):**
```json
{
  "success": true,
  "message": "Students retrieved successfully",
  "data": [
    {
      "id": 1,
      "name": "Aarav Sharma",
      "registerNumber": "REG-2024-001",
      "email": "aarav.sharma@example.com",
      "phoneNumber": "+919876543210",
      "department": "Computer Science",
      "year": "3rd Year",
      "gender": "Male"
    }
  ],
  "timestamp": "2026-12-27T15:00:00Z"
}
```

### 2. `GET /api/students/{id}`
**Response (`200 OK`):**
```json
{
  "success": true,
  "message": "Student retrieved successfully",
  "data": {
    "id": 1,
    "name": "Aarav Sharma",
    "registerNumber": "REG-2024-001",
    "email": "aarav.sharma@example.com",
    "phoneNumber": "+919876543210",
    "department": "Computer Science",
    "year": "3rd Year",
    "gender": "Male"
  },
  "timestamp": "2026-12-27T15:00:00Z"
}
```

### 3. `POST /api/students`
**Request Body:**
```json
{
  "name": "Rahesh",
  "registerNumber": "2026CSE001",
  "email": "rahesh@example.com",
  "phoneNumber": "9876543210",
  "department": "CSE",
  "year": "3rd Year",
  "gender": "Male"
}
```

**Response (`201 Created`):**
```json
{
  "success": true,
  "message": "Student registered successfully",
  "data": {
    "id": 4,
    "name": "Rahesh",
    "registerNumber": "2026CSE001",
    "email": "rahesh@example.com",
    "phoneNumber": "9876543210",
    "department": "CSE",
    "year": "3rd Year",
    "gender": "Male"
  },
  "timestamp": "2026-12-27T15:00:00Z"
}
```

### 4. `PUT /api/students/{id}`
**Request Body:**
```json
{
  "name": "Rahesh Kumar",
  "registerNumber": "2026CSE001",
  "email": "rahesh@example.com",
  "phoneNumber": "9876543210",
  "department": "CSE",
  "year": "4th Year",
  "gender": "Male"
}
```

**Response (`200 OK`):**
```json
{
  "success": true,
  "message": "Student updated successfully",
  "data": {
    "id": 4,
    "name": "Rahesh Kumar",
    "registerNumber": "2026CSE001",
    "email": "rahesh@example.com",
    "phoneNumber": "9876543210",
    "department": "CSE",
    "year": "4th Year",
    "gender": "Male"
  },
  "timestamp": "2026-12-27T15:00:00Z"
}
```

### 5. `DELETE /api/students/{id}`
**Response (`200 OK`):**
```json
{
  "success": true,
  "message": "Student deleted successfully",
  "data": null,
  "timestamp": "2026-12-27T15:00:00Z"
}
```

---

## Validation Rules & HTTP Status Codes

### Field Validation (`Student`)

| Field | Rules |
| --- | --- |
| `name` | Required (`@NotBlank`), `2–100` characters |
| `registerNumber` | Required (`@NotBlank`), unique, `3–30` characters, letters/digits/hyphens only (`^[A-Za-z0-9-]+$`) |
| `email` | Required (`@NotBlank`), unique, valid email format (`@Email`) |
| `phoneNumber` | Required (`@NotBlank`), `10–15` digits with optional leading `+` (`^\+?[0-9]{10,15}$`) |
| `department` | Required (`@NotBlank`), `2–60` characters |
| `year` | Required (`@NotBlank`), `1–30` characters (e.g. `"3rd Year"`) |
| `gender` | Required (`@NotBlank`), `Male`, `Female`, or `Other` (case-insensitive) |

### HTTP Status Codes

| Status Code | Meaning |
| --- | --- |
| `200 OK` | Request succeeded (`GET`, `PUT`, `DELETE`) |
| `201 Created` | New student registered (`POST`) |
| `400 Bad Request` | Bean validation failed, malformed JSON, or invalid path/type parameter |
| `404 Not Found` | Student ID does not exist |
| `409 Conflict` | Duplicate `registerNumber` or `email` |
| `500 Internal Server Error` | Unexpected server error |

**Sample Validation Error (`400 Bad Request`):**
```json
{
  "success": false,
  "message": "Validation failed",
  "data": {
    "email": "Email must be a valid email address",
    "phoneNumber": "Phone number must be 10 to 15 digits (optional leading +)"
  },
  "timestamp": "2026-12-27T15:00:00Z"
}
```

---

## Running Tests

Run the full Maven test suite:

```powershell
.\mvnw.cmd test
```

```bash
# macOS / Linux
./mvnw test
```

---

## Screenshots

Verification screenshots to capture and store in the `screenshots/` folder:

1. `01-get-all-students.png` — PowerShell `GET /api/students` (`200 OK`) returning all students.
2. `02-get-student-by-id.png` — PowerShell `GET /api/students/1` (`200 OK`) returning a single student by ID.
3. `03-post-create-student.png` — PowerShell `POST /api/students` (`201 Created`) registering a new student.
4. `04-put-update-student.png` — PowerShell `PUT /api/students/{id}` (`200 OK`) updating student details.
5. `05-delete-student.png` — PowerShell `DELETE /api/students/{id}` (`200 OK`) deleting a student.
6. `06-validation-error.png` — PowerShell `POST /api/students` with invalid input (`400 Bad Request`) or duplicate `registerNumber`/`email` (`409 Conflict`).
7. `07-maven-test-pass.png` — PowerShell output of `.\mvnw.cmd test` showing all 10 Maven tests passing.
