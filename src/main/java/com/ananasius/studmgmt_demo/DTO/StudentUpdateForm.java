package com.ananasius.studmgmt_demo.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

public record StudentUpdateForm(
        @Size(min = 1, max = 50) String name,

        @Min(value = 1) Integer classId

) {
}
