package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.dto.BatchRequestDTO;
import com.academic.academicenrollment.dto.BatchResponseDTO;
import com.academic.academicenrollment.entity.Batch;
import com.academic.academicenrollment.service.BatchService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/batches")
public class BatchController
{
    private BatchService batchService;

    public BatchController(BatchService batchService)
    {
        this.batchService = batchService;
    }

    @PostMapping("/post/{courseId}")
    public ResponseEntity<BatchResponseDTO> registerBatch(@Valid @RequestBody BatchRequestDTO batchRequestDTO, @PathVariable Integer courseId)
    {
        Batch batch1 = batchService.createBatch(batchRequestDTO, courseId );

        BatchResponseDTO batchResponseDTO = new BatchResponseDTO(batch1.getBatchId(),batch1.getBatchName(),
                batch1.getBatchSlot(),batch1.getBatchStatus(),batch1.getStartTime(),batch1.getEndTime(),
                batch1.getStartDate(),batch1.getEndDate(),batch1.getMaximumSeatCapacity(),batch1.getSeatAvailability(),
                batch1.getFeeAmount(),batch1.getCourse());

;        return ResponseEntity.status(HttpStatus.CREATED).body(batchResponseDTO);
    }

    @GetMapping
    public ResponseEntity<List<BatchResponseDTO>> getAllBatches()
    {
        List<Batch > batch = batchService.getAllBatches();

        List<BatchResponseDTO > batchResponseDTOS = new ArrayList<>();

        for(Batch batch1 : batch)
        {
            BatchResponseDTO batchResponseDTO = new BatchResponseDTO(batch1.getBatchId(),batch1.getBatchName(),
                    batch1.getBatchSlot(),batch1.getBatchStatus(),batch1.getStartTime(),batch1.getEndTime(),
                    batch1.getStartDate(),batch1.getEndDate(),batch1.getMaximumSeatCapacity(),batch1.getSeatAvailability(),
                    batch1.getFeeAmount(),batch1.getCourse());

            batchResponseDTOS.add(batchResponseDTO);
        }

        return ResponseEntity.status(HttpStatus.OK ).body(batchResponseDTOS);
    }

    @GetMapping("/{batchId}")
    public ResponseEntity<BatchResponseDTO> getBatchById(@PathVariable int batchId)
    {
        Batch batch = batchService.getBatchById(batchId).orElseThrow();

        BatchResponseDTO batchResponseDTO = new BatchResponseDTO(batch.getBatchId(),batch.getBatchName(),
                batch.getBatchSlot(),batch.getBatchStatus(),batch.getStartTime(),batch.getEndTime(),
                batch.getStartDate(),batch.getEndDate(),batch.getMaximumSeatCapacity(),batch.getSeatAvailability(),
                batch.getFeeAmount(),batch.getCourse());
        return ResponseEntity.status(HttpStatus.OK).body(batchResponseDTO);
    }

    @GetMapping("/name/{batchName}")
    public ResponseEntity<BatchResponseDTO > getBatchByName(@PathVariable String batchName)
    {
        Batch batch = batchService.getBatchByName(batchName ).orElseThrow();

        BatchResponseDTO batchResponseDTO = new BatchResponseDTO(batch.getBatchId(),batch.getBatchName(),
                batch.getBatchSlot(),batch.getBatchStatus(),batch.getStartTime(),batch.getEndTime(),
                batch.getStartDate(),batch.getEndDate(),batch.getMaximumSeatCapacity(),batch.getSeatAvailability(),
                batch.getFeeAmount(),batch.getCourse());
        return ResponseEntity.status(HttpStatus.OK).body(batchResponseDTO);
    }

    @GetMapping("/slot/{batchSlot}")
    public ResponseEntity<List<BatchResponseDTO>> getBatchBySlot(@PathVariable String batchSlot)
    {
        List<Batch > batch = batchService.getBatchBySlot(batchSlot);

        List<BatchResponseDTO > batchResponseDTOS = new ArrayList<>();

        for(Batch batch1 : batch)
        {
            BatchResponseDTO batchResponseDTO = new BatchResponseDTO(batch1.getBatchId(),batch1.getBatchName(),
                    batch1.getBatchSlot(),batch1.getBatchStatus(),batch1.getStartTime(),batch1.getEndTime(),
                    batch1.getStartDate(),batch1.getEndDate(),batch1.getMaximumSeatCapacity(),batch1.getSeatAvailability(),
                    batch1.getFeeAmount(),batch1.getCourse());
            batchResponseDTOS.add(batchResponseDTO);
        }
        return ResponseEntity .status(HttpStatus.OK ).body(batchResponseDTOS);
    }

    @PatchMapping("/cancel/{batchId}")
    public ResponseEntity<Void> cancelBatch(@PathVariable int batchId)
    {
        batchService.cancelBatch(batchId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("/patch/{batchId}")
    public ResponseEntity<BatchResponseDTO> updateBatchFields(@Valid @RequestBody BatchRequestDTO batchRequestDTO, @PathVariable int batchId)
    {
        Batch batch1 = batchService.updateBatchFields(batchRequestDTO, batchId);

        BatchResponseDTO batchResponseDTO = new BatchResponseDTO(batch1.getBatchId(),batch1.getBatchName(),
                batch1.getBatchSlot(),batch1.getBatchStatus(),batch1.getStartTime(),batch1.getEndTime(),
                batch1.getStartDate(),batch1.getEndDate(),batch1.getMaximumSeatCapacity(),batch1.getSeatAvailability(),
                batch1.getFeeAmount(),batch1.getCourse());


        return ResponseEntity.status(HttpStatus.OK).body(batchResponseDTO);
    }
}
