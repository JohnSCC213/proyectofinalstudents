package com.universidad.proyecto.dto;

import jakarta.validation.constraints.*;
import java.time.LocalDate;

public class StudentDTO {
    @NotBlank(message = "firstName es obligatorio")
    @Size(min=2, max=50)
    private String firstName;

    @NotBlank(message = "lastName es obligatorio")
    @Size(min=2, max=50)
    private String lastName;

    @NotBlank(message = "email es obligatorio")
    @Email(message = "email inválido")
    private String email;

    private LocalDate dateOfBirth;

    @Size(max=100)
    private String program;

    @Size(max=30)
    private String documentNumber;

    public StudentDTO() {}

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public LocalDate getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(LocalDate dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getProgram() { return program; }
    public void setProgram(String program) { this.program = program; }

    public String getDocumentNumber() { return documentNumber; }
    public void setDocumentNumber(String documentNumber) { this.documentNumber = documentNumber; }
}
