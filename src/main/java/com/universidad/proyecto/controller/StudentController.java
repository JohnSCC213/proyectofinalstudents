package com.universidad.proyecto.controller;

import com.universidad.proyecto.dto.StudentDTO;
import com.universidad.proyecto.model.Student;
import com.universidad.proyecto.service.StudentService;
import com.universidad.proyecto.util.PDFGeneratorUtil;

import jakarta.validation.Valid;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;
    private final PDFGeneratorUtil pdfUtil;

    public StudentController(StudentService service, PDFGeneratorUtil pdfUtil) {
        this.service = service;
        this.pdfUtil = pdfUtil;
    }

    @PostMapping
    public ResponseEntity<Student> create(@Valid @RequestBody StudentDTO dto) {
        Student created = service.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @GetMapping
    public ResponseEntity<List<Student>> getAll() {
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Student> getById(@PathVariable Long id) {
        return ResponseEntity.ok(service.getById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Student> update(@PathVariable Long id, @Valid @RequestBody StudentDTO dto) {
        return ResponseEntity.ok(service.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{id}/certificate")
    public ResponseEntity<byte[]> generateCertificate(@PathVariable Long id) {
        Student s = service.getById(id);
        try {
            byte[] pdf = pdfUtil.generateCertificatePdf(s);
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_PDF);
            headers.setContentDisposition(ContentDisposition.builder("inline")
                    .filename("certificate-"+s.getId()+".pdf").build());
            return new ResponseEntity<>(pdf, headers, HttpStatus.OK);
        } catch (Exception e) {
            throw new RuntimeException("Error al generar PDF: " + e.getMessage());
        }
    }
}
