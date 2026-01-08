package com.student.main.courseclient;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;


import com.student.main.config.FeignClientConfig;
import com.student.main.dto.CourseDTO;

@FeignClient(
		name = "course-client",
		url = "${application.services.course.url}",
		configuration = FeignClientConfig.class
)
public interface CourseClient {
	
	
	
	    @GetMapping("/courses/{id}")
	    ResponseEntity<CourseDTO> getCourseById(@PathVariable("id") Long id);
	


}
