package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.entity.Enrollment;
import com.academic.academicenrollment.service.EnrollmentService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/enrollments")
public class EnrollmentController
{
    private EnrollmentService enrollmentService;

    public EnrollmentController(EnrollmentService enrollmentService)
    {
        this.enrollmentService = enrollmentService;
    }

    @PostMapping
    public ResponseEntity<Enrollment> createEnrollment(@RequestBody Enrollment enrollment)
    {
        Enrollment enrollment1 = enrollmentService.createEnrollment(enrollment);
        return ResponseEntity.status(HttpStatus.CREATED).body(enrollment1);
    }

    @GetMapping
    public ResponseEntity<List <Enrollment >> getAllEnrollments()
    {
        List<Enrollment > enrollmentList = enrollmentService.getAllEnrollment();
        return ResponseEntity.status(HttpStatus.OK).body(enrollmentList);
    }

    @GetMapping("/{enrollmentId}")
    public ResponseEntity<Enrollment > getEnrollmentById(@PathVariable int enrollmentId)
    {
        Enrollment enrollment = enrollmentService.getEnrollmentById(enrollmentId).orElseThrow();
        return ResponseEntity.status(HttpStatus.OK).body(enrollment);
    }

    @GetMapping("/status/{enrollmentStatus}")
    public ResponseEntity<List<Enrollment>> getEnrollmentByStatus(@PathVariable String enrollmentStatus)
    {
        List<Enrollment > enrollmentList = enrollmentService.getEnrollmentByStatus(enrollmentStatus);
        return ResponseEntity.status(HttpStatus.OK).body(enrollmentList);
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<Enrollment>> getEnrollmentByStudentId(@PathVariable Integer studentId)
    {
        List<Enrollment > enrollmentList = enrollmentService.findByStudentId(studentId);
        return ResponseEntity.status(HttpStatus.OK).body(enrollmentList);
    }

    @GetMapping("/batch/{batchId}")
    public ResponseEntity<List<Enrollment>> getEnrollmentByBatchId(@PathVariable Integer batchId)
    {
        List<Enrollment > enrollmentList = enrollmentService.findByBatchId(batchId);
        return ResponseEntity.status(HttpStatus.OK).body(enrollmentList);
    }

    @PatchMapping("/confirm/{enrollmentId}")
    public ResponseEntity<Enrollment> confirmEnrollment(@PathVariable Integer enrollmentId)
    {
        Enrollment enrollment = enrollmentService.confirmEnrollment(enrollmentId);
        return ResponseEntity.status(HttpStatus.OK).body(enrollment);
    }

    @PatchMapping("/patch/{enrollmentId}")
    public ResponseEntity<Enrollment> updateEnrollmentFields(@RequestBody Enrollment enrollment ,
                                                             @PathVariable int enrollmentId)
    {
        Enrollment enrollment1 = enrollmentService.updateEnrollmentFields(enrollment,enrollmentId);

        return ResponseEntity.status(HttpStatus.OK).body(enrollment1);
    }



}
