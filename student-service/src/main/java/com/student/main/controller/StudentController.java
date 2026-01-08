package com.student.main.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.student.main.dto.CourseDTO;
import com.student.main.serviceImpl.StudentServiceImpl;



@RestController
public class StudentController {

    private final StudentServiceImpl studentService;

    @Autowired
    public StudentController(StudentServiceImpl studentService) {
        this.studentService = studentService;
    }

    @GetMapping("/students/{id}/course")
    public CourseDTO getStudentCourse(@PathVariable Long id) {
        return studentService.getCourseById(id);
    }
}
