package com.academic.academicenrollment.repository;

import com.academic.academicenrollment.entity.Trainer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface TrainerRepository extends JpaRepository<Trainer, Integer>
{
    List<Trainer > findTrainerBytrainerName(String trainerName);
    boolean existsByEmail(String email);
}
