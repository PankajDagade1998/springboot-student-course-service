package com.course.main.service;

import java.util.List;

import com.course.main.entity.Course;

public interface CourseService {

	Course getCourseById(Long id);

	List<Course> getAllCourse();

}
