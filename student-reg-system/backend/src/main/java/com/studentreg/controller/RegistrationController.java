package com.studentreg.controller;

import com.studentreg.model.*;
import com.studentreg.service.RegistrationService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registrations")
public class RegistrationController {

    private final RegistrationService service;

    public RegistrationController(RegistrationService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<ApiResponse<Registration>> register(
            @Valid @RequestBody Registration r) {
        return ResponseEntity.status(201)
                .body(ApiResponse.created("Registered successfully", service.register(r)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Registration>>> getAll() {
        return ResponseEntity.ok(
                ApiResponse.ok("All registrations", service.getAllRegistrations()));
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<ApiResponse<List<Registration>>> getByStudent(
            @PathVariable Long studentId) {
        return ResponseEntity.ok(
                ApiResponse.ok("Registrations fetched", service.getByStudent(studentId)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> remove(@PathVariable Long id) {
        service.removeRegistration(id);
        return ResponseEntity.ok(ApiResponse.ok("Registration removed", null));
    }
}
