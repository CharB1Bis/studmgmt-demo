package com.ananasius.studmgmt_demo.repository;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.ananasius.studmgmt_demo.entity.Course;

@SpringBootTest
public class CourseRepoTests {
    @Autowired
    CourseRepo repo;

    @Test
    @Transactional
    public void test() {
        List<Course> results = repo.findAll();
        for (Course result : results) {
            System.out.println(result.toString());
        }

        Course idResult = repo.findById(1).orElseThrow();
        System.out.println("id: 1, test >>" + idResult.toString());
    }

}
