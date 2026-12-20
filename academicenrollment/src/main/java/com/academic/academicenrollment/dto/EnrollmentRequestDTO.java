package com.academic.academicenrollment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentRequestDTO
{
    @NotBlank
    @Pattern(regexp = "^(NOT_STARTED|IN_PROGRESS|COMPLETED)$")
    private String completionStatus;

}
