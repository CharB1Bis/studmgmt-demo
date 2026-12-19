package com.ananasius.studmgmt_demo.DTO;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record StudentRegisterForm(
        @NotNull @Min(value = 1) Integer classId,

        @NotBlank @Size(min = 1, max = 50) String name

) {
}
