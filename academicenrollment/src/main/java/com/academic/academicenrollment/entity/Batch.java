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
import java.time.LocalTime;

@Getter
@Setter
@Entity
@Table(name = "batch")
public class Batch
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer batchId;
    private String batchName;
    private String batchSlot;
    private String batchStatus;
    private LocalTime startTime;
    private LocalTime endTime;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer maximumSeatCapacity;
    private Integer seatAvailability;
    private Integer feeAmount;

    @ManyToOne
    @JoinColumn(name = "courseId")
    private Course course;
}
