package com.academic.academicenrollment.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentResponseDTO
{
    private Integer studentId;
    private String name;
    private String email;
    private String phoneNumber;
    private String studentStatus;
    private String educationBackground;


}
