package com.studentreg.service;

import com.studentreg.dao.*;
import com.studentreg.exception.*;
import com.studentreg.model.Registration;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class RegistrationService {

    private final RegistrationDAO registrationDAO;
    private final StudentDAO      studentDAO;
    private final CourseDAO       courseDAO;

    public RegistrationService(RegistrationDAO r, StudentDAO s, CourseDAO c) {
        this.registrationDAO = r;
        this.studentDAO      = s;
        this.courseDAO       = c;
    }

    public Registration register(Registration reg) {
        studentDAO.findById(reg.getStudentId()).orElseThrow(() ->
            new ResourceNotFoundException("Student not found with id: " + reg.getStudentId()));
        courseDAO.findById(reg.getCourseId()).orElseThrow(() ->
            new ResourceNotFoundException("Course not found with id: " + reg.getCourseId()));
        if (registrationDAO.alreadyRegistered(reg.getStudentId(), reg.getCourseId()))
            throw new DuplicateRegistrationException(
                "Student is already registered for this course.");
        if (reg.getRegistrationDate() == null)
            reg.setRegistrationDate(LocalDate.now());
        return registrationDAO.register(reg);
    }

    public List<Registration> getAllRegistrations() {
        return registrationDAO.findAll();
    }

    public List<Registration> getByStudent(Long studentId) {
        studentDAO.findById(studentId).orElseThrow(() ->
            new ResourceNotFoundException("Student not found with id: " + studentId));
        return registrationDAO.findByStudentId(studentId);
    }

    public void removeRegistration(Long id) {
        registrationDAO.findById(id).orElseThrow(() ->
            new ResourceNotFoundException("Registration not found with id: " + id));
        registrationDAO.delete(id);
    }
}
