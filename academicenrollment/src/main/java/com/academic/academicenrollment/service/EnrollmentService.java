package com.academic.academicenrollment.service;

import com.academic.academicenrollment.entity.Enrollment;
import com.academic.academicenrollment.repository.EnrollmentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class EnrollmentService
{
    private EnrollmentRepository enrollmentRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository)
    {
        this.enrollmentRepository = enrollmentRepository;
    }

    public Enrollment createEnrollment(Enrollment enrollment)
    {
        enrollment.setEnrollmentStatus("PENDING");

        enrollment.setEnrollmentDate(LocalDate.now());
        return enrollmentRepository.save(enrollment);
    }

    public Enrollment confirmEnrollment(Integer enrollmentId)
    {
        Enrollment enrollment = enrollmentRepository.findById(enrollmentId).orElseThrow();

        if(enrollment.getEnrollmentStatus().equals("PENDING"))
        {
            enrollment.setEnrollmentStatus("CONFIRMED");
        }

        return enrollmentRepository.save(enrollment);
    }

    public List<Enrollment> getAllEnrollment()
    {
        return enrollmentRepository.findAll();
    }

    public Optional<Enrollment> getEnrollmentById(Integer enrollmentId)
    {
        return enrollmentRepository.findById(enrollmentId);
    }

    public List<Enrollment > getEnrollmentByStatus(String enrollmentStatus)
    {
        return enrollmentRepository.findByEnrollmentStatus(enrollmentStatus);
    }

    public List<Enrollment > findByStudentId(Integer studentId)
    {
        return enrollmentRepository.findByStudent_StudentId(studentId);
    }

    public List<Enrollment > findByBatchId(Integer batchId)
    {
        return enrollmentRepository.findByBatch_BatchId(batchId);
    }

    public Enrollment updateEnrollmentFields(Enrollment enrollment , Integer enrollmentId)
    {
        Optional<Enrollment > enrollmentOptional = enrollmentRepository.findById(enrollmentId);

        Enrollment existingEnrollment = enrollmentOptional.orElseThrow();

        if(enrollment.getEnrollmentDate() != null)
        {
            existingEnrollment.setEnrollmentDate(enrollment.getEnrollmentDate());
        }

        if(enrollment.getCompletionStatus() != null)
        {
            existingEnrollment.setCompletionStatus(enrollment.getCompletionStatus());
        }

        return enrollmentRepository.save(existingEnrollment);
    }
}
