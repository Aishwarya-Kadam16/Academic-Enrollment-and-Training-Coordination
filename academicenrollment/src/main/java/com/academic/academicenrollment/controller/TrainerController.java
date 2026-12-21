package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.dto.TrainerRequestDTO;
import com.academic.academicenrollment.dto.TrainerResponseDTO;
import com.academic.academicenrollment.entity.Trainer;
import com.academic.academicenrollment.service.TrainerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.lang.Boolean;
import java.util.Optional;

@RestController
@RequestMapping("/trainers")
public class TrainerController
{
    private TrainerService trainerService;

    public TrainerController(TrainerService trainerService)
    {
        this.trainerService = trainerService;
    }

    @PostMapping("/create")
    public ResponseEntity<TrainerResponseDTO> createTrainer(@Valid @RequestBody TrainerRequestDTO trainerRequestDTO)
    {
        Trainer trainer1 = trainerService.registerTrainer(trainerRequestDTO);

        TrainerResponseDTO trainerResponseDTO = new TrainerResponseDTO(trainer1.getTrainerId(),
                trainer1.getTrainerName(),trainer1.getPhoneNumber(),trainer1.getEmail(),
                trainer1.getEducationBackground(),trainer1.getJoiningDate(),
                trainer1.getPreviousWorkExperience());

        return ResponseEntity.status(HttpStatus.CREATED).body(trainerResponseDTO);
    }

    @GetMapping
    public ResponseEntity<List<TrainerResponseDTO>> getAllTrainers()
    {
        List<Trainer> trainer1 = trainerService.getAllTrainers();

        List<TrainerResponseDTO> trainerResponseDTOS = new ArrayList<>();

        for(Trainer trainer : trainer1)
        {
            TrainerResponseDTO trainerResponseDTO = new TrainerResponseDTO(trainer.getTrainerId(),
                    trainer.getTrainerName(),trainer.getPhoneNumber(),trainer.getEmail(),
                    trainer.getEducationBackground(),trainer.getJoiningDate(),
                    trainer.getPreviousWorkExperience());

            trainerResponseDTOS.add(trainerResponseDTO);
        }
        return ResponseEntity.status(HttpStatus.OK).body(trainerResponseDTOS);
    }

    @GetMapping("/Id/{trainerId}")
    public ResponseEntity<TrainerResponseDTO> getTrainerById(@PathVariable Integer trainerId)
    {
        Trainer trainer1 = trainerService.getTrainerById(trainerId).orElseThrow();

        TrainerResponseDTO trainerResponseDTO = new TrainerResponseDTO(trainer1.getTrainerId(),
                trainer1.getTrainerName(),trainer1.getPhoneNumber(),trainer1.getEmail(),
                trainer1.getEducationBackground(),trainer1.getJoiningDate(),
                trainer1.getPreviousWorkExperience());
        return ResponseEntity.status(HttpStatus.OK).body(trainerResponseDTO);
    }

    @GetMapping("/Name/{trainerName}")
    public ResponseEntity<List<TrainerResponseDTO>> getTrainerByName(@PathVariable String trainerName)
    {
        List<Trainer> trainer1 = trainerService.getTrainerByName(trainerName);

        List<TrainerResponseDTO> trainerResponseDTOS = new ArrayList<>();

        for(Trainer trainer : trainer1)
        {
            TrainerResponseDTO trainerResponseDTO = new TrainerResponseDTO(trainer.getTrainerId(),
                    trainer.getTrainerName(),trainer.getPhoneNumber(),trainer.getEmail(),
                    trainer.getEducationBackground(),trainer.getJoiningDate(),trainer.getPreviousWorkExperience());

            trainerResponseDTOS.add(trainerResponseDTO);
        }
        return ResponseEntity.status(HttpStatus.OK).body(trainerResponseDTOS);
    }

    @GetMapping("/Email/{email}")
    public ResponseEntity<Boolean> existsByEmail(@PathVariable String email)
    {
        Boolean exists = trainerService.existsByEmail(email);

        return ResponseEntity.status(HttpStatus.OK).body(exists);

    }

    @DeleteMapping("/delete/{trainerId}")
    public ResponseEntity<Void> deleteTrainerById(@PathVariable Integer trainerId)
    {
        trainerService.deleteTrainerById(trainerId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/update/{trainerId}")
    public ResponseEntity<TrainerResponseDTO> updateTrainer(@Valid @RequestBody TrainerRequestDTO trainerRequestDTO,
                                                 @PathVariable Integer trainerId)
    {
        Trainer trainer1 = trainerService.updateTrainer(trainerRequestDTO,trainerId);

        TrainerResponseDTO trainerResponseDTO = new TrainerResponseDTO(trainer1.getTrainerId(),
                trainer1.getTrainerName(),trainer1.getPhoneNumber(),trainer1.getEmail(),
                trainer1.getEducationBackground(),trainer1.getJoiningDate(),trainer1.getPreviousWorkExperience());

        return ResponseEntity.status(HttpStatus.OK).body(trainerResponseDTO);
    }

    @PatchMapping("/patch/{trainerId}")
    public ResponseEntity<TrainerResponseDTO> patchTrainer(@RequestBody TrainerRequestDTO trainerRequestDTO,
                                                @PathVariable Integer trainerId)
    {
        Trainer trainer1 = trainerService.patchTrainer(trainerRequestDTO,trainerId);
        TrainerResponseDTO trainerResponseDTO = new TrainerResponseDTO(trainer1.getTrainerId(),
                trainer1.getTrainerName(),trainer1.getPhoneNumber(),trainer1.getEmail(),
                trainer1.getEducationBackground(),trainer1.getJoiningDate(),trainer1.getPreviousWorkExperience());

        return ResponseEntity.status(HttpStatus.OK).body(trainerResponseDTO);
    }
}
