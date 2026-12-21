package com.ananasius.studmgmt_demo.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ananasius.studmgmt_demo.DTO.ClassResponse;
import com.ananasius.studmgmt_demo.entity.ClassEntity;
import com.ananasius.studmgmt_demo.service.ClassService;

@RestController
@RequestMapping("/api/class")
public class ClassController {

    private final ClassService classService;

    public ClassController(ClassService classService) {
        this.classService = classService;
    }

    @GetMapping
    public List<ClassResponse> getAllClasses() {
        List<ClassEntity> classes = classService.findAllClasses();
        return classService.toResponses(classes);
    }

}
