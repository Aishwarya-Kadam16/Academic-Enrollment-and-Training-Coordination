package com.academic.academicenrollment.dto;

import com.academic.academicenrollment.entity.Course;
import com.academic.academicenrollment.entity.Trainer;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SyllabusResponseDTO
{
    private Integer syllabusId;
    private String topicName;
    private Integer topicOrder;

    private Course course;

    private Trainer trainer;
}
