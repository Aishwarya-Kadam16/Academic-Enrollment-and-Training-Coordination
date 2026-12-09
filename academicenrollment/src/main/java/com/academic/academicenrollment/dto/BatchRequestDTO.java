package com.academic.academicenrollment.dto;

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
public class BatchRequestDTO
{
    private String batchName;
    private String batchSlot;
    private LocalTime startTime;
    private LocalTime endTime;
    private LocalDate startDate;
    private LocalDate endDate;
    private Integer maximumSeatCapacity;
    private Integer seatAvailability;
    private Integer feeAmount;
}
