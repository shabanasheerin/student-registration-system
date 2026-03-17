package com.studentreg.service;

import com.studentreg.dao.CourseDAO;
import com.studentreg.exception.ResourceNotFoundException;
import com.studentreg.model.Course;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseDAO courseDAO;

    public CourseService(CourseDAO courseDAO) {
        this.courseDAO = courseDAO;
    }

    public Course addCourse(Course course) {
        return courseDAO.save(course);
    }

    public List<Course> getAllCourses() {
        return courseDAO.findAll();
    }

    public Course getCourseById(Long id) {
        return courseDAO.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Course not found with id: " + id));
    }

    public Course updateCourse(Long id, Course course) {
        courseDAO.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Course not found with id: " + id));
        return courseDAO.update(id, course);
    }

    public void deleteCourse(Long id) {
        courseDAO.findById(id)
            .orElseThrow(() ->
                new ResourceNotFoundException("Course not found with id: " + id));
        courseDAO.delete(id);
    }
}
