package com.universidad.proyecto.service;

import com.universidad.proyecto.dto.StudentDTO;
import com.universidad.proyecto.exception.StudentNotFoundException;
import com.universidad.proyecto.model.Student;
import com.universidad.proyecto.repository.StudentRepository;
import org.junit.jupiter.api.*;
import org.mockito.*;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class StudentServiceImplTest {

    @Mock
    private StudentRepository repo;

    private StudentServiceImpl service;

    @BeforeEach
    void setup() {
        MockitoAnnotations.openMocks(this);
        service = new StudentServiceImpl(repo);
    }

    @Test
    void createStudent_success() {
        StudentDTO dto = new StudentDTO();
        dto.setFirstName("Ana");
        dto.setLastName("Gomez");
        dto.setEmail("ana@g.com");

        when(repo.findByEmail(dto.getEmail())).thenReturn(Optional.empty());

        Student saved = new Student();
        saved.setId(1L);
        saved.setFirstName(dto.getFirstName());
        saved.setLastName(dto.getLastName());
        saved.setEmail(dto.getEmail());

        when(repo.save(any(Student.class))).thenReturn(saved);

        Student result = service.create(dto);
        assertNotNull(result);
        assertEquals(1L, result.getId());
        verify(repo).save(any(Student.class));
    }

    @Test
    void getById_notFound_throws() {
        when(repo.findById(99L)).thenReturn(Optional.empty());
        assertThrows(StudentNotFoundException.class, () -> service.getById(99L));
    }
}
