package com.student.api;

import static org.hamcrest.Matchers.greaterThanOrEqualTo;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.student.api.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void shouldReturnAllSampleStudents() throws Exception {
        mockMvc.perform(get("/api/students"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.length()").value(greaterThanOrEqualTo(3)));
    }

    @Test
    void shouldReturnStudentById() throws Exception {
        mockMvc.perform(get("/api/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.registerNumber").value("REG-2024-001"));
    }

    @Test
    void shouldReturn404WhenStudentNotFound() throws Exception {
        mockMvc.perform(get("/api/students/999"))
                .andExpect(status().isNotFound())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    void shouldRegisterNewStudent() throws Exception {
        Student student = new Student(
                null,
                "Ananya Iyer",
                "REG-2024-100",
                "ananya.iyer@example.com",
                "+919876501234",
                "Information Technology",
                "2nd Year",
                "Female");

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(student)))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.id").isNumber())
                .andExpect(jsonPath("$.data.registerNumber").value("REG-2024-100"));
    }

    @Test
    void shouldAcceptStringYearPayloadOnPost() throws Exception {
        String json = """
                {"department":"CSE","name":"Rahesh","year":"3rd Year","registerNumber":"2026CSE001","email":"rahesh@example.com","gender":"Male","phoneNumber":"9876543210"}
                """;

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.success").value(true))
                .andExpect(jsonPath("$.data.name").value("Rahesh"))
                .andExpect(jsonPath("$.data.year").value("3rd Year"))
                .andExpect(jsonPath("$.data.registerNumber").value("2026CSE001"));
    }

    @Test
    void shouldReturn400ForInvalidStudentInput() throws Exception {
        Student invalid = new Student(null, "A", "!", "bad-email", "123", "", "", "Unknown");

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(invalid)))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.success").value(false))
                .andExpect(jsonPath("$.data.email").exists())
                .andExpect(jsonPath("$.data.registerNumber").exists());
    }

    @Test
    void shouldReturn409ForDuplicateRegisterNumberOrEmail() throws Exception {
        Student duplicate = new Student(
                null,
                "Duplicate User",
                "REG-2024-001",
                "unique@example.com",
                "+919876543211",
                "Computer Science",
                "1st Year",
                "Male");

        mockMvc.perform(post("/api/students")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(duplicate)))
                .andExpect(status().isConflict())
                .andExpect(jsonPath("$.success").value(false));
    }

    @Test
    void shouldUpdateExistingStudent() throws Exception {
        Student update = new Student(
                null,
                "Aarav Sharma Updated",
                "REG-2024-001",
                "aarav.sharma@example.com",
                "+919876543210",
                "Computer Science",
                "4th Year",
                "Male");

        mockMvc.perform(put("/api/students/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(update)))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.data.name").value("Aarav Sharma Updated"))
                .andExpect(jsonPath("$.data.year").value("4th Year"));
    }

    @Test
    void shouldDeleteStudent() throws Exception {
        mockMvc.perform(delete("/api/students/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.success").value(true));

        mockMvc.perform(get("/api/students/1"))
                .andExpect(status().isNotFound());
    }
}
