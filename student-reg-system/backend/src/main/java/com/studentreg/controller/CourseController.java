package com.studentreg.controller;

import com.studentreg.model.*;
import com.studentreg.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/courses")
public class CourseController {

    private final CourseService service;

    public CourseController(CourseService service) { this.service = service; }

    @PostMapping
    public ResponseEntity<ApiResponse<Course>> add(@Valid @RequestBody Course c) {
        return ResponseEntity.status(201)
                .body(ApiResponse.created("Course added successfully", service.addCourse(c)));
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<Course>>> getAll() {
        return ResponseEntity.ok(ApiResponse.ok("Courses fetched", service.getAllCourses()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> getById(@PathVariable Long id) {
        return ResponseEntity.ok(ApiResponse.ok("Course fetched", service.getCourseById(id)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Course>> update(
            @PathVariable Long id, @Valid @RequestBody Course c) {
        return ResponseEntity.ok(ApiResponse.ok("Course updated", service.updateCourse(id, c)));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Void>> delete(@PathVariable Long id) {
        service.deleteCourse(id);
        return ResponseEntity.ok(ApiResponse.ok("Course deleted", null));
    }
}
