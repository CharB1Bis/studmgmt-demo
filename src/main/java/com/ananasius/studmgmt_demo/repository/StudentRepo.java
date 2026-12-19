package com.ananasius.studmgmt_demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ananasius.studmgmt_demo.entity.ClassEntity;
import com.ananasius.studmgmt_demo.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Integer> {

    List<Student> findByClassEntity(ClassEntity classEntity);
}
