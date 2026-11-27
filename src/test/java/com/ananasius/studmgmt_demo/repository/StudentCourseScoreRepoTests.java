package com.ananasius.studmgmt_demo.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.ananasius.studmgmt_demo.entity.StudentCourseScore;
import com.ananasius.studmgmt_demo.entity.StudentCourseScoreId;

@SpringBootTest
public class StudentCourseScoreRepoTests {
    @Autowired
    StudentCourseScoreRepo repo;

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

    @Test
    @Transactional
    public void testUpdate() {
        StudentCourseScoreId id = new StudentCourseScoreId(1, 1);
        StudentCourseScore score = repo.findById(id).orElseThrow();

        score.setScore(Integer.valueOf(100));
        repo.flush();

        assertEquals(100, repo.findById(id).orElseThrow().getScore());
    }

}
