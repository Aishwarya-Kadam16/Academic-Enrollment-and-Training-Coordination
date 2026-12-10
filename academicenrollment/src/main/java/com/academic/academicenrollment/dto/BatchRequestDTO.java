package com.academic.academicenrollment.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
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

    @NotBlank
    @Pattern(regexp ="^[A-Za-z0-9 ]+$")
    private String batchName;

    @NotBlank
    @Pattern(regexp ="^[A-Za-z ]+$")
    private String batchSlot;

    @NotNull
    private LocalTime startTime;

    @NotNull
    private LocalTime endTime;

    @NotNull
    private LocalDate startDate;

    @NotNull
    private LocalDate endDate;

    @NotNull
    @Positive
    private Integer maximumSeatCapacity;

    @NotNull
    private Integer seatAvailability;

    @NotNull
    @Positive
    private Integer feeAmount;
}
