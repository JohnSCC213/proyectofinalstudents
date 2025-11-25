package com.universidad.proyecto.service;

import com.universidad.proyecto.dto.StudentDTO;
import com.universidad.proyecto.exception.BadRequestException;
import com.universidad.proyecto.exception.StudentNotFoundException;
import com.universidad.proyecto.model.Student;
import com.universidad.proyecto.repository.StudentRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
@Transactional
public class StudentServiceImpl implements StudentService {

    private final StudentRepository repo;

    public StudentServiceImpl(StudentRepository repo) {
        this.repo = repo;
    }

    @Override
    public Student create(StudentDTO dto) {
        repo.findByEmail(dto.getEmail()).ifPresent(s -> {
            throw new BadRequestException("Email ya existe");
        });
        Student s = new Student();
        s.setFirstName(dto.getFirstName());
        s.setLastName(dto.getLastName());
        s.setEmail(dto.getEmail());
        s.setDateOfBirth(dto.getDateOfBirth());
        s.setProgram(dto.getProgram());
        s.setDocumentNumber(dto.getDocumentNumber());
        return repo.save(s);
    }

    @Override
    public List<Student> getAll() {
        List<Student> all = repo.findAll();
        return all.stream()
                .sorted((a,b) -> {
                    int cmp = a.getLastName().compareToIgnoreCase(b.getLastName());
                    return cmp != 0 ? cmp : a.getFirstName().compareToIgnoreCase(b.getFirstName());
                })
                .collect(Collectors.toList());
    }

    @Override
    public Student getById(Long id) {
        return repo.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
    }

    @Override
    public Student update(Long id, StudentDTO dto) {
        Student existing = repo.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
        if(!existing.getEmail().equals(dto.getEmail())){
            repo.findByEmail(dto.getEmail()).ifPresent(s -> { throw new BadRequestException("Email ya existe"); });
        }
        existing.setFirstName(dto.getFirstName());
        existing.setLastName(dto.getLastName());
        existing.setEmail(dto.getEmail());
        existing.setDateOfBirth(dto.getDateOfBirth());
        existing.setProgram(dto.getProgram());
        existing.setDocumentNumber(dto.getDocumentNumber());
        return repo.save(existing);
    }

    @Override
    public void delete(Long id) {
        Student existing = repo.findById(id).orElseThrow(() -> new StudentNotFoundException(id));
        repo.delete(existing);
    }
}
