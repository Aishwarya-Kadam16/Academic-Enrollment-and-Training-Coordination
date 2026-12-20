package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.entity.Trainer;
import com.academic.academicenrollment.service.TrainerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    public ResponseEntity<Trainer> createTrainer(@RequestBody Trainer trainer)
    {
        Trainer trainer1 = trainerService.registerTrainer(trainer);
        return ResponseEntity.status(HttpStatus.CREATED).body(trainer1);
    }

    @GetMapping
    public ResponseEntity<List<Trainer>> getAllTrainers()
    {
        List<Trainer> trainer1 = trainerService.getAllTrainers();

        return ResponseEntity.status(HttpStatus.OK).body(trainer1);
    }

    @GetMapping("/Id/{trainerId}")
    public ResponseEntity<Trainer> getTrainerById(@PathVariable Integer trainerId)
    {
        Trainer trainer1 = trainerService.getTrainerById(trainerId).orElseThrow();

        return ResponseEntity.status(HttpStatus.OK).body(trainer1);
    }

    @GetMapping("/Name/{trainerName}")
    public ResponseEntity<List<Trainer>> getTrainerByName(@PathVariable String trainerName)
    {
        List<Trainer> trainer1 = trainerService.getTrainerByName(trainerName);

        return ResponseEntity.status(HttpStatus.OK).body(trainer1);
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
    public ResponseEntity<Trainer> updateTrainer(@RequestBody Trainer trainer,
                                                 @PathVariable Integer trainerId)
    {
        Trainer trainer1 = trainerService.updateTrainer(trainer,trainerId);
        return ResponseEntity.status(HttpStatus.OK).body(trainer1);
    }

    @PatchMapping("/patch/{trainerId}")
    public ResponseEntity<Trainer> patchTrainer(@RequestBody Trainer trainer,
                                                @PathVariable Integer trainerId)
    {
        Trainer trainer1 = trainerService.patchTrainer(trainer,trainerId);
        return ResponseEntity.status(HttpStatus.OK).body(trainer1);
    }
}
