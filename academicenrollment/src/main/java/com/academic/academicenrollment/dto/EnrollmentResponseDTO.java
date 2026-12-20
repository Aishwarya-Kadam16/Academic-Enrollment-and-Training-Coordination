package com.academic.academicenrollment.dto;

import com.academic.academicenrollment.entity.Batch;
import com.academic.academicenrollment.entity.Student;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class EnrollmentResponseDTO
{
    private Integer enrollmentId;
    private LocalDate enrollmentDate;
    private String completionStatus;
    private String enrollmentStatus;
    private Student student;
    private Batch batch;
}
