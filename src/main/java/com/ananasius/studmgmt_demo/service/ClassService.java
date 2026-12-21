package com.ananasius.studmgmt_demo.service;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.ananasius.studmgmt_demo.DTO.ClassResponse;
import com.ananasius.studmgmt_demo.entity.ClassEntity;
import com.ananasius.studmgmt_demo.repository.ClassEntityRepo;

@Service
public class ClassService {
    private final ClassEntityRepo classRepo;

    public ClassService(ClassEntityRepo classRepo) {
        this.classRepo = classRepo;
    }

    private void validateClassId(int classId) {
        if (classId <= 0) {
            throw new IllegalArgumentException("Invalid class id!");
        }
    }

    @Transactional
    public List<ClassEntity> findAllClasses() {
        return classRepo.findAll();
    }

    @Transactional
    public ClassEntity findClassById(int classId) {
        validateClassId(classId);

        return classRepo.findById(classId)
                .orElseThrow(() -> new IllegalArgumentException("Class not found!"));
    }

    /* Mappers */
    @Transactional
    public ClassResponse toResponse(ClassEntity classEntity) {
        return new ClassResponse(
                classEntity.getId(),
                classEntity.getTeacher());
    }

    @Transactional
    public List<ClassResponse> toResponses(List<ClassEntity> classes) {
        return classes.stream().map(this::toResponse).toList();
    }

}
