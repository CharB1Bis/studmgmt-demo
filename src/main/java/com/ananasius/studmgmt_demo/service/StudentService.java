package com.ananasius.studmgmt_demo.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ananasius.studmgmt_demo.entity.*;
import com.ananasius.studmgmt_demo.repository.*;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@Service
public class StudentService {
    private final StudentRepo studentRepo;
    private final ClassEntityRepo classRepo;
    private final CourseRepo courseRepo;
    private final StudentCourseScoreRepo scoreRepo;

    @PersistenceContext
    EntityManager em;

    public StudentService(StudentRepo studentRepo, ClassEntityRepo classRepo, CourseRepo courseRepo,
            StudentCourseScoreRepo scoreRepo) {
        this.studentRepo = studentRepo;
        this.classRepo = classRepo;
        this.courseRepo = courseRepo;
        this.scoreRepo = scoreRepo;
    }

    @Transactional
    public Student registerStudent(String name, int classId) {
        if (name == null || name.isBlank() || name.length() > 50) {
            throw new IllegalArgumentException("Invalid student name!");
        }

        ClassEntity classEntity = classRepo.findById(classId)
                .orElseThrow(() -> new IllegalArgumentException("Class not found!"));

        Student newStudent = new Student(name, classEntity);

        return studentRepo.save(newStudent);
    }

    @Transactional
    public StudentCourseScore enrollCourse(int studentId, int courseId) {
        if (studentId <= 0 || courseId <= 0) {
            throw new IllegalArgumentException("Invalid student / course ID!");
        }

        Student student = studentRepo.findById(studentId).orElseThrow(
                () -> new IllegalArgumentException("Student not found!"));
        Course course = courseRepo.findById(courseId).orElseThrow(
                () -> new IllegalArgumentException("Course not found!"));
        if (scoreRepo.existsById(new StudentCourseScoreId(studentId, courseId))) {
            throw new IllegalArgumentException("Enrolled already!");
        }

        StudentCourseScore enrollment = new StudentCourseScore(student, course);

        return scoreRepo.save(enrollment);
    }

    @Transactional
    public void withdrawCourse(int studentId, int courseId) {
        if (studentId <= 0 || courseId <= 0) {
            throw new IllegalArgumentException("Invalid student / course ID!");
        }
        StudentCourseScore withdraw = scoreRepo.findById(new StudentCourseScoreId(studentId, courseId)).orElseThrow(
                () -> new IllegalArgumentException("Enrollment record not exist!"));
        if (withdraw.getScore() != null) {
            throw new IllegalArgumentException("Can not withdraw!");
        }

        scoreRepo.delete(withdraw);
    }

    @Transactional
    public StudentCourseScore updateScore(int studentId, int courseId, Integer score) {
        if (studentId <= 0 || courseId <= 0) {
            throw new IllegalArgumentException("Invalid student / course ID!");
        }
        if (score != null && (score < 0 || score > 100)) { // 記得處理 null
            throw new IllegalArgumentException("Invalid score!");
        }
        StudentCourseScore record = scoreRepo.findById(new StudentCourseScoreId(studentId, courseId)).orElseThrow(
                () -> new IllegalArgumentException("Enrollment record not exist!"));

        record.setScore(score);

        return record;
    }
}
