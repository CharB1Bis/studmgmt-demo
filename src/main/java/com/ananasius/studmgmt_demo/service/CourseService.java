package com.ananasius.studmgmt_demo.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.ananasius.studmgmt_demo.DTO.StudentCourseResponse;
import com.ananasius.studmgmt_demo.entity.Course;
import com.ananasius.studmgmt_demo.repository.CourseRepo;

@Service
public class CourseService {

    private final CourseRepo courseRepo;

    public CourseService(CourseRepo courseRepo) {
        this.courseRepo = courseRepo;
    }

    public List<StudentCourseResponse> findAllCourses() {
        return courseRepo.findAll()
                .stream()
                .map(this::toCourseResponse)
                .toList();
    }

    private StudentCourseResponse toCourseResponse(Course course) {

        return new StudentCourseResponse(
                course.getId(),
                course.getName(),
                course.getCredit(),
                null);
    }
}
