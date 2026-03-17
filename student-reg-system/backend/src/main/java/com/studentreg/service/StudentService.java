package com.studentreg.service;

import com.studentreg.dao.StudentDAO;
import com.studentreg.exception.EmailAlreadyExistsException;
import com.studentreg.exception.ResourceNotFoundException;
import com.studentreg.model.Student;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class StudentService {

    private final StudentDAO studentDAO;

    public StudentService(StudentDAO studentDAO) {
        this.studentDAO = studentDAO;
    }

    public Student addStudent(Student student) {
        if (studentDAO.existsByEmail(student.getEmail())) {
            throw new EmailAlreadyExistsException(
                "A student with email '" + student.getEmail() + "' already exists.");
        }
        return studentDAO.save(student);
    }

    public List<Student> getAllStudents() {
        return studentDAO.findAll();
    }

    public Student getStudentById(Long id) {
        return studentDAO.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Student not found with id: " + id));
    }

    public Student updateStudent(Long id, Student student) {
        // ensure student exists
        studentDAO.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Student not found with id: " + id));

        // guard email uniqueness (allow same student to keep same email)
        if (studentDAO.existsByEmailExcludingId(student.getEmail(), id)) {
            throw new EmailAlreadyExistsException(
                "Email '" + student.getEmail() + "' is already used by another student.");
        }
        return studentDAO.update(id, student);
    }

    public void deleteStudent(Long id) {
        studentDAO.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Student not found with id: " + id));
        studentDAO.delete(id);
    }
}
