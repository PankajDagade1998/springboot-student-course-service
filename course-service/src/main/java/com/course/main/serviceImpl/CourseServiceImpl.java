package com.course.main.serviceImpl;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.course.main.entity.Course;
import com.course.main.service.CourseService;

import jakarta.annotation.PostConstruct;

@Service
public class CourseServiceImpl implements CourseService {
	

	private List<Course> courses;
	
	@PostConstruct
    public void init() {
        courses = new ArrayList<>();
        courses.add(new Course(1L, "Java Basics", "Introduction to Java programming"));
        courses.add(new Course(2L, "Spring Boot", "Building REST APIs with Spring Boot"));
        courses.add(new Course(3L, "Microservices", "Designing microservice architecture"));
    }

	@Override
	public Course getCourseById(Long id) {
	    return courses.stream()
	            .filter(course -> course.getId().equals(id)) // filter by id
	            .findFirst()
	            .orElse(null); // return null if not found
	}

	@Override
	public List<Course> getAllCourse() {
		
		return courses;
	}


}
