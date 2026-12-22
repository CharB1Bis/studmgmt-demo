package com.ananasius.studmgmt_demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ananasius.studmgmt_demo.DTO.StudentCourseResponse;
import com.ananasius.studmgmt_demo.service.CourseService;

@RestController
@RequestMapping("/api/course")
public class CourseController {
    private final CourseService courseService;

    public CourseController(CourseService courseService) {
        this.courseService = courseService;
    }

    @GetMapping
    public List<StudentCourseResponse> getAllCourse() {
        return courseService.findAllCourses();
    }

}
