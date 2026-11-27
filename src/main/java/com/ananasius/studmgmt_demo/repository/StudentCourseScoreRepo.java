package com.ananasius.studmgmt_demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ananasius.studmgmt_demo.entity.StudentCourseScore;
import com.ananasius.studmgmt_demo.entity.StudentCourseScoreId;

public interface StudentCourseScoreRepo extends JpaRepository<StudentCourseScore, StudentCourseScoreId> {

}
