package com.ananasius.studmgmt_demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ananasius.studmgmt_demo.entity.Course;

public interface CourseRepo extends JpaRepository<Course, Integer> {

}
