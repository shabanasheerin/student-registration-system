package com.studentreg.controller;

import com.studentreg.model.*;
import com.studentreg.service.StudentService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private final StudentService service;

    public StudentController(StudentService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<ApiResponse<Student>> add(@Valid @RequestBody Student s) {
        return ResponseEntity.status(201)
                .body(ApiResponse.created("Student added successfully", service.addStudent(s)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Student>>> getAll() {
        return ResponseEntity.ok(
                ApiResponse.ok("Students fetched", service.getAllStudents()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Student>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(
                ApiResponse.ok("Student fetched", service.getStudentById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Student>> update(
            @PathVariable Long id, @Valid @RequestBody Student s) {
        return ResponseEntity.ok(
                ApiResponse.ok("Student updated", service.updateStudent(id, s)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.deleteStudent(id);
        return ResponseEntity.ok(ApiResponse.ok("Student deleted", null));
    }
}
