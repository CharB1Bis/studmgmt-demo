package com.ananasius.studmgmt_demo.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ananasius.studmgmt_demo.entity.StudentCourseScore;

@Service
public class SwitchCourseService {
    private final StudentService studentService;

    public SwitchCourseService(StudentService studentService) {
        this.studentService = studentService;
    }

    @Transactional
    public StudentCourseScore switchCourse(int studentId, int oldCourseId, int newCourseId) {
        if (studentId <= 0 || oldCourseId <= 0 || newCourseId <= 0) {
            throw new IllegalArgumentException("Invalid student / course ID!");
        }
        if (oldCourseId == newCourseId) {
            throw new IllegalArgumentException("Same course ID!");
        }

        studentService.withdrawCourse(studentId, oldCourseId);
        return studentService.enrollCourse(studentId, newCourseId);
    }
}
