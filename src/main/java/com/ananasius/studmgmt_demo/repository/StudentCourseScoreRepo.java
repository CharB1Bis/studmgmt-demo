package com.ananasius.studmgmt_demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;

import com.ananasius.studmgmt_demo.entity.StudentCourseScore;
import com.ananasius.studmgmt_demo.entity.StudentCourseScoreId;

public interface StudentCourseScoreRepo extends JpaRepository<StudentCourseScore, StudentCourseScoreId> {

    @EntityGraph(attributePaths = "course")
    List<StudentCourseScore> findByStudent_Id(int studentId);

}
