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
public class AttendanceResponseDTO
{
    private Integer attendanceId;
    private LocalDate attendanceDate;
    private String attendanceStatus;

    private Student student;
    private Batch batch;
}
