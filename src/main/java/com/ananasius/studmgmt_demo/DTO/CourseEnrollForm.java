package com.ananasius.studmgmt_demo.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record CourseEnrollForm(
        @NotNull @Min(1) Integer courseId) {
}
