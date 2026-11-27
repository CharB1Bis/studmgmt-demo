package com.ananasius.studmgmt_demo.repository;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.ananasius.studmgmt_demo.entity.ClassEntity;

@SpringBootTest
public class ClassEntityRepoTests {
    @Autowired
    ClassEntityRepo repo;

    @Test
    @Transactional
    public void test() {
        List<ClassEntity> results = repo.findAll();
        for (ClassEntity result : results) {
            System.out.println(result.toString());
        }

        ClassEntity idResult = repo.findById(1).orElseThrow();
        System.out.println("id: 1, test >>" + idResult.toString());
    }

}
