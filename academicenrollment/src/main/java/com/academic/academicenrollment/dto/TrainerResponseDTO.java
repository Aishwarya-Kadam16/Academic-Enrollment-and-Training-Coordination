package com.academic.academicenrollment.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TrainerResponseDTO
{
    private Integer trainerId;
    private String trainerName;
    private String phoneNumber;
    private String email;
    private String educationBackground;
    private LocalDate joiningDate;
    private String previousWorkExperience;
}
