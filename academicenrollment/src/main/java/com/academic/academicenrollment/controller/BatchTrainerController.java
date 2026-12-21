package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.entity.BatchTrainer;
import com.academic.academicenrollment.service.BatchTrainerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/batchtrainer")
public class BatchTrainerController
{
    private final BatchTrainerService batchTrainerService;

    public BatchTrainerController(BatchTrainerService batchTrainerService)
    {
        this.batchTrainerService = batchTrainerService;
    }

    @PostMapping("/post/{batchId}/{trainerId}")
    public ResponseEntity<BatchTrainer> assignTrainer(@PathVariable Integer batchId,@PathVariable Integer trainerId)
    {
        BatchTrainer batchTrainer = batchTrainerService.assignTrainer(batchId,trainerId);

        return ResponseEntity.status(HttpStatus.CREATED).body(batchTrainer);
    }

    @GetMapping("/get/{batchId}")
    public ResponseEntity<List<BatchTrainer>> findAllTrainers(@PathVariable Integer batchId)
    {
        List<BatchTrainer> batchTrainers = batchTrainerService.findAllTrainers(batchId);

        return ResponseEntity.status(HttpStatus.OK).body(batchTrainers);
    }

    @DeleteMapping("/remove/{batchId}/{trainerId}")
    public ResponseEntity<Void> removeTrainer(@PathVariable Integer batchId, @PathVariable Integer trainerId)
    {
        batchTrainerService.removeTrainer(batchId,trainerId);

        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
