package com.ananasius.studmgmt_demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ananasius.studmgmt_demo.entity.Student;

public interface StudentRepo extends JpaRepository<Student, Integer> {

}
