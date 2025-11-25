package com.universidad.proyecto.service;

import com.universidad.proyecto.dto.StudentDTO;
import com.universidad.proyecto.model.Student;

import java.util.List;

public interface StudentService {
    Student create(StudentDTO dto);
    List<Student> getAll();
    Student getById(Long id);
    Student update(Long id, StudentDTO dto);
    void delete(Long id);
}
