package com.academic.academicenrollment.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "feedbackAndIssueReporting")
public class FeedbackAndIssueReporting
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer feedbackId;
    private String feedback;
    private String issueDescription;
    private LocalDate submissionDate;
    private String status;

    @ManyToOne
    @JoinColumn(name = "studentId")
    private Student student;

    @ManyToOne(optional = false)
    @JoinColumn(name = "batchId", nullable = false)
    private Batch batch;

}
