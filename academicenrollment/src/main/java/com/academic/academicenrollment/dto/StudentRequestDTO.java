package com.academic.academicenrollment.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class StudentRequestDTO
{
    private String name;
    private String email;
    private String phoneNumber;
    private String educationBackground;

}
