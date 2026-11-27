package com.ananasius.studmgmt_demo.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ananasius.studmgmt_demo.entity.ClassEntity;

public interface ClassEntityRepo extends JpaRepository<ClassEntity, Integer> {

}
