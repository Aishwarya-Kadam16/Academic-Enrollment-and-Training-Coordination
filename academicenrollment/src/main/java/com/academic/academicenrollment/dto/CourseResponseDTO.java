package com.academic.academicenrollment.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CourseResponseDTO
{
    private Integer courseId;
    private String courseName;
    private String duration;
    private String description;

}
