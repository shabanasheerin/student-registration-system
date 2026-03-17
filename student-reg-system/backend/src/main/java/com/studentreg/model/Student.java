package com.studentreg.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public class Student {

    private Long          studentId;

    @NotBlank(message = "Name is required")
    @Size(max = 100, message = "Name must be at most 100 characters")
    private String        name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email format is invalid")
    @Size(max = 150, message = "Email must be at most 150 characters")
    private String        email;

    @NotBlank(message = "Department is required")
    @Size(max = 100, message = "Department must be at most 100 characters")
    private String        department;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /* ── constructors ── */
    public Student() {}

    public Student(Long studentId, String name, String email, String department) {
        this.studentId  = studentId;
        this.name       = name;
        this.email      = email;
        this.department = department;
    }

    /* ── getters / setters ── */
    public Long          getStudentId()                        { return studentId; }
    public void          setStudentId(Long studentId)          { this.studentId = studentId; }
    public String        getName()                             { return name; }
    public void          setName(String name)                  { this.name = name; }
    public String        getEmail()                            { return email; }
    public void          setEmail(String email)                { this.email = email; }
    public String        getDepartment()                       { return department; }
    public void          setDepartment(String department)      { this.department = department; }
    public LocalDateTime getCreatedAt()                        { return createdAt; }
    public void          setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt()                        { return updatedAt; }
    public void          setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
