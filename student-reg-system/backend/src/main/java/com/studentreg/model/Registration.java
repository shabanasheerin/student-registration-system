package com.studentreg.model;

import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public class Registration {

    private Long      registrationId;

    @NotNull(message = "studentId is required")
    private Long      studentId;

    @NotNull(message = "courseId is required")
    private Long      courseId;

    private LocalDate registrationDate;

    /* enriched join fields — populated by DAO queries */
    private String    studentName;
    private String    studentEmail;
    private String    studentDepartment;
    private String    courseName;
    private String    trainerName;

    /* ── constructors ── */
    public Registration() {}

    /* ── getters / setters ── */
    public Long      getRegistrationId()                           { return registrationId; }
    public void      setRegistrationId(Long registrationId)        { this.registrationId = registrationId; }
    public Long      getStudentId()                                { return studentId; }
    public void      setStudentId(Long studentId)                  { this.studentId = studentId; }
    public Long      getCourseId()                                 { return courseId; }
    public void      setCourseId(Long courseId)                    { this.courseId = courseId; }
    public LocalDate getRegistrationDate()                         { return registrationDate; }
    public void      setRegistrationDate(LocalDate registrationDate){ this.registrationDate = registrationDate; }
    public String    getStudentName()                              { return studentName; }
    public void      setStudentName(String studentName)            { this.studentName = studentName; }
    public String    getStudentEmail()                             { return studentEmail; }
    public void      setStudentEmail(String studentEmail)          { this.studentEmail = studentEmail; }
    public String    getStudentDepartment()                        { return studentDepartment; }
    public void      setStudentDepartment(String d)                { this.studentDepartment = d; }
    public String    getCourseName()                               { return courseName; }
    public void      setCourseName(String courseName)              { this.courseName = courseName; }
    public String    getTrainerName()                              { return trainerName; }
    public void      setTrainerName(String trainerName)            { this.trainerName = trainerName; }
}
