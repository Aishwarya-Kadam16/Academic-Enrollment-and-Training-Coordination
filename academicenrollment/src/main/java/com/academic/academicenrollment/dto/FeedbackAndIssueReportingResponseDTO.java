package com.academic.academicenrollment.dto;

import com.academic.academicenrollment.entity.Batch;
import com.academic.academicenrollment.entity.Student;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class FeedbackAndIssueReportingResponseDTO
{
    private Integer feedbackId;
    private String feedback;
    private String issueDescription;
    private LocalDate submissionDate;
    private String status;

    private Student student;
    private Batch batch;
}
