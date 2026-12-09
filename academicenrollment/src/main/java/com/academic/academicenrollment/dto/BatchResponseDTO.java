package com.academic.academicenrollment.dto;

import com.academic.academicenrollment.entity.Course;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class BatchResponseDTO
{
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
    private Course course;

}
