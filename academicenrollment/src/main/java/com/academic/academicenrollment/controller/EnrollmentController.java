package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.dto.EnrollmentRequestDTO;
import com.academic.academicenrollment.dto.EnrollmentResponseDTO;
import com.academic.academicenrollment.entity.Enrollment;
import com.academic.academicenrollment.service.EnrollmentService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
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

    @PostMapping("/post/{studentId}/{batchId}")
    public ResponseEntity<EnrollmentResponseDTO> createEnrollment(@Valid @RequestBody EnrollmentRequestDTO enrollmentRequestDTO,
                                                                  @PathVariable Integer studentId,
                                                                  @PathVariable Integer batchId)
    {
        Enrollment enrollment1 = enrollmentService.createEnrollment(enrollmentRequestDTO,studentId, batchId);

        EnrollmentResponseDTO enrollmentResponseDTO= new EnrollmentResponseDTO(enrollment1.getEnrollmentId(),
                enrollment1.getEnrollmentDate(),enrollment1.getCompletionStatus(),
                enrollment1.getEnrollmentStatus(),enrollment1.getStudent(),enrollment1.getBatch());
        return ResponseEntity.status(HttpStatus.CREATED).body(enrollmentResponseDTO);
    }

    @GetMapping
    public ResponseEntity<List<EnrollmentResponseDTO>> getAllEnrollments()
    {
        List<Enrollment > enrollmentList = enrollmentService.getAllEnrollment();

        List<EnrollmentResponseDTO> enrollmentResponseDTOS= new ArrayList<>();

        for(Enrollment enrollment : enrollmentList)
        {
            EnrollmentResponseDTO enrollmentResponseDTO = new EnrollmentResponseDTO(enrollment.getEnrollmentId(),
                    enrollment.getEnrollmentDate(),enrollment.getCompletionStatus(),
                    enrollment.getEnrollmentStatus(),enrollment.getStudent(),enrollment.getBatch());

            enrollmentResponseDTOS.add(enrollmentResponseDTO);
        }
        return ResponseEntity.status(HttpStatus.OK).body(enrollmentResponseDTOS);
    }

    @GetMapping("/{enrollmentId}")
    public ResponseEntity<EnrollmentResponseDTO > getEnrollmentById(@PathVariable int enrollmentId)
    {
        Enrollment enrollment = enrollmentService.getEnrollmentById(enrollmentId).orElseThrow();

        EnrollmentResponseDTO enrollmentResponseDTO = new EnrollmentResponseDTO(enrollment.getEnrollmentId(),
                enrollment.getEnrollmentDate(),enrollment.getCompletionStatus(),enrollment.getEnrollmentStatus(),
                enrollment.getStudent(),enrollment.getBatch());
        return ResponseEntity.status(HttpStatus.OK).body(enrollmentResponseDTO);
    }

    @GetMapping("/status/{enrollmentStatus}")
    public ResponseEntity<List<EnrollmentResponseDTO>> getEnrollmentByStatus(@PathVariable String enrollmentStatus)
    {
        List<Enrollment > enrollmentList = enrollmentService.getEnrollmentByStatus(enrollmentStatus);

        List<EnrollmentResponseDTO > enrollmentResponseDTOS = new ArrayList<>();

        for(Enrollment enrollment : enrollmentList)
        {
            EnrollmentResponseDTO enrollmentResponseDTO = new EnrollmentResponseDTO(enrollment.getEnrollmentId(),
                    enrollment.getEnrollmentDate(),enrollment.getCompletionStatus(),
                    enrollment.getEnrollmentStatus(),enrollment.getStudent(),enrollment.getBatch());

            enrollmentResponseDTOS.add(enrollmentResponseDTO);
        }
        return ResponseEntity.status(HttpStatus.OK).body(enrollmentResponseDTOS);
    }

    @GetMapping("/student/{studentId}")
    public ResponseEntity<List<EnrollmentResponseDTO>> getEnrollmentByStudentId(@PathVariable Integer studentId)
    {
        List<Enrollment > enrollmentList = enrollmentService.findByStudentId(studentId);

        List<EnrollmentResponseDTO > enrollmentResponseDTOS = new ArrayList<>();

        for(Enrollment enrollment : enrollmentList)
        {
            EnrollmentResponseDTO enrollmentResponseDTO = new EnrollmentResponseDTO(enrollment.getEnrollmentId(),
                    enrollment.getEnrollmentDate(),enrollment.getCompletionStatus(),
                    enrollment.getEnrollmentStatus(),enrollment.getStudent(),enrollment.getBatch());

            enrollmentResponseDTOS.add(enrollmentResponseDTO);
        }
        return ResponseEntity.status(HttpStatus.OK).body(enrollmentResponseDTOS);
    }

    @GetMapping("/batch/{batchId}")
    public ResponseEntity<List<EnrollmentResponseDTO>> getEnrollmentByBatchId(@PathVariable Integer batchId)
    {
        List<Enrollment > enrollmentList = enrollmentService.findByBatchId(batchId);

        List<EnrollmentResponseDTO > enrollmentResponseDTOS = new ArrayList<>();

        for(Enrollment enrollment : enrollmentList)
        {
            EnrollmentResponseDTO enrollmentResponseDTO = new EnrollmentResponseDTO(enrollment.getEnrollmentId(),
                    enrollment.getEnrollmentDate(),enrollment.getCompletionStatus(),
                    enrollment.getEnrollmentStatus(),enrollment.getStudent(),enrollment.getBatch());

            enrollmentResponseDTOS.add(enrollmentResponseDTO);
        }
        return ResponseEntity.status(HttpStatus.OK).body(enrollmentResponseDTOS);

    }

    @PatchMapping("/confirm/{enrollmentId}")
    public ResponseEntity<EnrollmentResponseDTO> confirmEnrollment(@PathVariable Integer enrollmentId)
    {
        Enrollment enrollment = enrollmentService.confirmEnrollment(enrollmentId);

        EnrollmentResponseDTO enrollmentResponseDTO = new EnrollmentResponseDTO(enrollment.getEnrollmentId(),
                enrollment.getEnrollmentDate(),enrollment.getCompletionStatus(),enrollment.getEnrollmentStatus(),
                enrollment.getStudent(),enrollment.getBatch());
        return ResponseEntity.status(HttpStatus.OK).body(enrollmentResponseDTO);
    }

    @PatchMapping("/patch/{enrollmentId}")
    public ResponseEntity<EnrollmentResponseDTO> updateEnrollmentFields(@Valid @RequestBody EnrollmentRequestDTO  enrollmentRequestDTO ,
                                                             @PathVariable int enrollmentId)
    {
        Enrollment enrollment1 = enrollmentService.updateEnrollmentFields(enrollmentRequestDTO ,enrollmentId);

        EnrollmentResponseDTO enrollmentResponseDTO = new EnrollmentResponseDTO(enrollment1.getEnrollmentId(),
                enrollment1.getEnrollmentDate(),enrollment1.getCompletionStatus(),
                enrollment1.getEnrollmentStatus(),enrollment1.getStudent(),enrollment1.getBatch());

        return ResponseEntity.status(HttpStatus.OK).body(enrollmentResponseDTO);
    }
}
