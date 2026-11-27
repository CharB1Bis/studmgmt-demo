package com.ananasius.studmgmt_demo.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;

import java.util.List;

import org.junit.jupiter.api.Disabled;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.ananasius.studmgmt_demo.entity.Course;
import com.ananasius.studmgmt_demo.entity.Student;
import com.ananasius.studmgmt_demo.entity.StudentCourseScore;
import com.ananasius.studmgmt_demo.entity.StudentCourseScoreId;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;

@SpringBootTest
public class StudentCourseScoreRepoTests {
    @Autowired
    StudentCourseScoreRepo repo;
    @Autowired
    StudentRepo studentRepo;
    @Autowired
    CourseRepo courseRepo;

    @PersistenceContext
    private EntityManager em;

    @Test
    @Disabled
    @Transactional
    public void testEnroll() {
        Student student = studentRepo.findById(3).orElseThrow();
        Course course = courseRepo.findById(3).orElseThrow();

        StudentCourseScore enrollment = new StudentCourseScore(student, course);

        repo.saveAndFlush(enrollment);
    }

    @Test
    @Transactional
    public void unenrollTest() {
        var id = new StudentCourseScoreId(1, 2);
        StudentCourseScore unenrollment = repo.findById(id).orElseThrow();

        System.out.println(unenrollment.toString());

        repo.delete(unenrollment);
        repo.flush();

        assertFalse(repo.existsById(id));
    }

    @Test
    @Disabled
    @Transactional
    public void testUpdate() {
        StudentCourseScoreId id = new StudentCourseScoreId(1, 1);
        StudentCourseScore score = repo.findById(id).orElseThrow();

        score.setScore(100);

        em.flush(); // 將變更同步至 DB
        em.clear(); // 清除 Persistence Context

        StudentCourseScore result = repo.findById(id).orElseThrow();

        assertEquals(100, result.getScore());
    }

    @Test
    @Transactional
    public void test() {
        List<StudentCourseScore> results = repo.findAll();
        for (StudentCourseScore result : results) {
            System.out.println(result.toString());
        }

        StudentCourseScore idResult = repo.findById(new StudentCourseScoreId(1, 1)).orElseThrow();
        System.out.println("id: 1, test >>" + idResult.toString());
    }
}
