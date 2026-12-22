package com.academic.academicenrollment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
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
public class AttendanceRequestDTO
{
    @NotNull
    private LocalDate attendanceDate;

    @NotBlank
    @Pattern(regexp = "^[A-Z]+$")
    private String attendanceStatus;
}
