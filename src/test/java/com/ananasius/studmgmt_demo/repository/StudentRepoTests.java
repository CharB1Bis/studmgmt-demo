package com.ananasius.studmgmt_demo.repository;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

// import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import com.ananasius.studmgmt_demo.entity.ClassEntity;
import com.ananasius.studmgmt_demo.entity.Student;

@SpringBootTest
public class StudentRepoTests {

    @Autowired
    StudentRepo repo;
    @Autowired
    ClassEntityRepo classRepo;

    @Test
    @Transactional
    public void testInsert() {

        ClassEntity desClass = classRepo.findById(1).orElseThrow();

        Student student = new Student("山田太郎", desClass);

        Student saved = repo.save(student);

        assertNotNull(saved);
        assertTrue(saved.getId() > 0);
        assertEquals("山田太郎", saved.getName());
        assertEquals(desClass.getId(), saved.getClassEntity().getId());
    }

    /*
     * @Test
     *
     * @Transactional
     * public void test() {
     * List<Student> results = repo.findAll();
     * for (Student result : results) {
     * System.out.println(result.toString());
     * }
     *
     * Student idResult = repo.findById(1).orElseThrow();
     * System.out.println("test(id: 1) >> " + idResult.toString());
     * }
     */

}
