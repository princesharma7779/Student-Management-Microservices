package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.example.entity.Course;
import com.example.repository.CourseRepository;

@Service
public class CourseService {

    private final CourseRepository repository;

    public CourseService(CourseRepository repository) {
        this.repository = repository;
    }

    // Add Course
    public Course addCourse(Course course) {
        return repository.save(course);
    }

    // Get All Courses
    public List<Course> getAllCourses() {
        return repository.findAll();
    }

    // Get Course By ID
    public Course getCourseById(Long id) {
        return repository.findById(id).orElse(null);
    }

    // Update Course
    public Course updateCourse(Long id, Course newCourse) {

        Course course = repository.findById(id).orElse(null);

        if (course == null) {
            return null;
        }

        course.setCourseName(newCourse.getCourseName());
        course.setDuration(newCourse.getDuration());
        course.setFees(newCourse.getFees());

        return repository.save(course);
    }

    // Delete Course
    public void deleteCourse(Long id) {
        repository.deleteById(id);
    }
    
}