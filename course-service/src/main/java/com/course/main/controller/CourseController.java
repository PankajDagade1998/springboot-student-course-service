package com.course.main.controller;

import java.util.*;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.course.main.entity.Course;
import com.course.main.service.CourseService;


@RestController
@RequestMapping("/course")
public class CourseController {
	
	@Autowired private CourseService courseService;
	
	
	@GetMapping("/courses/{id}")
	public ResponseEntity<Course> getCourseById(@PathVariable Long id)
	{
		Course courseId = courseService.getCourseById(id);
		return new ResponseEntity<Course>(courseId, HttpStatus.OK);
	}
	
	@GetMapping("/courses")
	public ResponseEntity<List<Course>> getAllCourse(){
		List<Course> courses  = courseService.getAllCourse();
		return new ResponseEntity<List<Course>>(courses, HttpStatus.OK);
	}
	
	
	 
	 

}
