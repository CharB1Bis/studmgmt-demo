package com.ananasius.studmgmt_demo.DTO;

public record StudentCourseResponse(
        int courseId,
        String courseName,
        int credit,
        Integer score) {

}
