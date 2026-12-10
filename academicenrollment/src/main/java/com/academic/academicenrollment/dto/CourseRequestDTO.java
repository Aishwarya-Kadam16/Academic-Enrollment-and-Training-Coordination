package com.academic.academicenrollment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CourseRequestDTO
{
    @NotBlank
    @Pattern(regexp = "^[A-Za-z ]+$")
    private String courseName;

    @NotBlank
    @Pattern(regexp = "^[A-Za-z0-9 ]+$")
    private String duration;

    @Pattern(regexp = "^[A-Za-z0-9 ,./-]+$")
    @NotBlank
    private String description;
}
