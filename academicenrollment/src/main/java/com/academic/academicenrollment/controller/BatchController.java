package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.entity.Batch;
import com.academic.academicenrollment.service.BatchService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    public ResponseEntity<Batch> registerBatch(@RequestBody Batch batch,@PathVariable Integer courseId)
    {
        Batch batch1 = batchService.createBatch(batch, courseId );
        return ResponseEntity.status(HttpStatus.CREATED).body(batch1);
    }

    @GetMapping
    public ResponseEntity<List<Batch>> getAllBatches()
    {
        List<Batch > batch = batchService.getAllBatches();
        return ResponseEntity.status(HttpStatus.OK ).body(batch);
    }

    @GetMapping("/{batchId}")
    public ResponseEntity<Batch> getBatchById(@PathVariable int batchId)
    {
        Batch batch = batchService.getBatchById(batchId).orElseThrow();
        return ResponseEntity.status(HttpStatus.OK).body(batch);
    }

    @GetMapping("/name/{batchName}")
    public ResponseEntity<Batch > getBatchByName(@PathVariable String batchName)
    {
        Batch batch = batchService.getBatchByName(batchName ).orElseThrow();
        return ResponseEntity.status(HttpStatus.OK).body(batch);
    }

    @GetMapping("/slot/{batchSlot}")
    public ResponseEntity<List<Batch>> getBatchBySlot(@PathVariable String batchSlot)
    {
        List<Batch > batch = batchService.getBatchBySlot(batchSlot);
        return ResponseEntity .status(HttpStatus.OK ).body(batch);
    }

    @PatchMapping("/cancel/{batchId}")
    public ResponseEntity<Void> cancelBatch(@PathVariable int batchId)
    {
        batchService.cancelBatch(batchId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PatchMapping("/patch/{batchId}")
    public ResponseEntity<Batch> updateBatchFields(@RequestBody Batch batch, @PathVariable int batchId)
    {
        Batch batch1 = batchService.updateBatchFields(batch, batchId);
        return ResponseEntity.status(HttpStatus.OK).body(batch1);
    }
}
