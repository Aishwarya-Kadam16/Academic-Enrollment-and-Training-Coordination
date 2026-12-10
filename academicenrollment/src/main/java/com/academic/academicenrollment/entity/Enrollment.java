package com.academic.academicenrollment.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.JoinColumn;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "enrollment")
public class Enrollment
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer enrollmentId;
    private LocalDate enrollmentDate;
    private String completionStatus;
    private String enrollmentStatus;

    @ManyToOne
    @JoinColumn(name = "studentId")
    private Student student;

    @ManyToOne
    @JoinColumn(name = "batchId")
    private Batch batch;





}
