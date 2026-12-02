package com.example.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.entity.Student;
import com.example.repository.StudentRepository;
import com.example.dto.CourseResponse;
import com.example.dto.StudentResponse;

@Service
public class StudentService {

    private final StudentRepository studentRepository;
    private final RestTemplate restTemplate;

    // Constructor
    public StudentService(StudentRepository studentRepository,
                          RestTemplate restTemplate) {

        this.studentRepository = studentRepository;
        this.restTemplate = restTemplate;
    }

    // Add Student
    public Student addStudent(Student student) {
        return studentRepository.save(student);
    }

    // Get All Students
    public List<Student> getAllStudents() {
        return studentRepository.findAll();
    }

    // Get Student By ID
    public Student getStudentById(Long id) {
        return studentRepository.findById(id).orElse(null);
    }

    // Delete Student
    public void deleteStudent(Long id) {
        studentRepository.deleteById(id);
    }

    // Get Course From Course Service
    public CourseResponse getCourseById(Long courseId) {

        String url = "http://course-service/"+courseId; 

        return restTemplate.getForObject(url, CourseResponse.class);
    }

    // Get Student With Course Details
    public StudentResponse getStudentWithCourse(Long id) {

        Student student = studentRepository.findById(id).orElse(null);

        if (student == null) {
            return null;
        }

        CourseResponse course = getCourseById(student.getCourseId());

        StudentResponse response = new StudentResponse();

        response.setId(student.getId());
        response.setName(student.getName());
        response.setEmail(student.getEmail());
        response.setCourseId(student.getCourseId());
        response.setCourse(course);

        return response;
    }
}