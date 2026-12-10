package com.academic.academicenrollment.entity;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "trainer")
public class Trainer
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)

    private Integer trainerId;
    private String trainerName;
    private String phoneNumber;
    private String email;
    private String educationBackground;
    private LocalDate joiningDate;
    private String previousWorkExperience;

}
