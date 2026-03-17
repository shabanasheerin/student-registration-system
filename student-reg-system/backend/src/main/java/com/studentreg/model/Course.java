package com.studentreg.model;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;

public class Course {

    private Long          courseId;

    @NotBlank(message = "Course name is required")
    @Size(max = 150, message = "Course name must be at most 150 characters")
    private String        courseName;

    @NotBlank(message = "Trainer name is required")
    @Size(max = 100, message = "Trainer name must be at most 100 characters")
    private String        trainerName;

    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    /* ── constructors ── */
    public Course() {}

    public Course(Long courseId, String courseName, String trainerName) {
        this.courseId    = courseId;
        this.courseName  = courseName;
        this.trainerName = trainerName;
    }

    /* ── getters / setters ── */
    public Long          getCourseId()                         { return courseId; }
    public void          setCourseId(Long courseId)            { this.courseId = courseId; }
    public String        getCourseName()                       { return courseName; }
    public void          setCourseName(String courseName)      { this.courseName = courseName; }
    public String        getTrainerName()                      { return trainerName; }
    public void          setTrainerName(String trainerName)    { this.trainerName = trainerName; }
    public LocalDateTime getCreatedAt()                        { return createdAt; }
    public void          setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
    public LocalDateTime getUpdatedAt()                        { return updatedAt; }
    public void          setUpdatedAt(LocalDateTime updatedAt) { this.updatedAt = updatedAt; }
}
