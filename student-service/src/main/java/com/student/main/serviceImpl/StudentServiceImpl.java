package com.student.main.serviceImpl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.main.courseclient.CourseClient;
import com.student.main.dto.CourseDTO;
import com.student.main.service.StudentService;

@Service
public class StudentServiceImpl implements StudentService {

    private final CourseClient courseClient;

    @Autowired
    public StudentServiceImpl(CourseClient courseClient) {
        this.courseClient = courseClient;
    }

    @Override
    public CourseDTO getCourseById(Long id) {
        return courseClient.getCourseById(id).getBody();
    }

	
}
