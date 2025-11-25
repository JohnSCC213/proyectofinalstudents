package com.universidad.proyecto.controller;

import com.universidad.proyecto.service.StudentService;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.junit.jupiter.api.*;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.beans.factory.annotation.Autowired;

import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = StudentController.class)
class StudentControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private StudentService service;

    @Autowired
    private ObjectMapper objectMapper;

    @Test
    void createStudent_endpoint_returnsCreated() throws Exception {
        String json = "{"firstName":"Ana","lastName":"Gomez","email":"ana@g.com"}";

        when(service.create(any())).thenAnswer(invocation -> {
            com.universidad.proyecto.model.Student s = new com.universidad.proyecto.model.Student();
            s.setId(1L); s.setFirstName("Ana"); s.setLastName("Gomez"); s.setEmail("ana@g.com");
            return s;
        });

        mockMvc.perform(post("/api/students")
                .contentType("application/json")
                .content(json))
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.id").value(1));
    }
}
