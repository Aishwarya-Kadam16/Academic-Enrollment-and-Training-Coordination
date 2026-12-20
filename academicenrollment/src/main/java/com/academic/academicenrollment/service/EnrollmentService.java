package com.academic.academicenrollment.service;

import com.academic.academicenrollment.dto.EnrollmentRequestDTO;
import com.academic.academicenrollment.entity.Batch;
import com.academic.academicenrollment.entity.Enrollment;
import com.academic.academicenrollment.entity.Student;
import com.academic.academicenrollment.repository.BatchRepository;
import com.academic.academicenrollment.repository.EnrollmentRepository;
import com.academic.academicenrollment.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class EnrollmentService
{
    private EnrollmentRepository enrollmentRepository;
    private StudentRepository studentRepository;
    private BatchRepository batchRepository;

    public EnrollmentService(EnrollmentRepository enrollmentRepository,
                             StudentRepository studentRepository,
                             BatchRepository batchRepository)
    {
        this.enrollmentRepository = enrollmentRepository;
        this.studentRepository = studentRepository;
        this.batchRepository = batchRepository;
    }

    public Enrollment createEnrollment(EnrollmentRequestDTO enrollmentRequestDTO,Integer studentId,
                                       Integer batchId)
    {
        Enrollment enrollment = new Enrollment();

        Student student = studentRepository.findById(studentId).orElseThrow();
        Batch batch = batchRepository.findById(batchId ).orElseThrow();
        enrollment.setEnrollmentStatus("PENDING");

        enrollment.setEnrollmentDate(LocalDate.now());
        enrollment.setCompletionStatus(enrollmentRequestDTO.getCompletionStatus());
        enrollment.setStudent(student);
        enrollment.setBatch(batch);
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

    public Enrollment updateEnrollmentFields(EnrollmentRequestDTO enrollmentRequestDTO , Integer enrollmentId)
    {
        Optional<Enrollment > enrollmentOptional = enrollmentRepository.findById(enrollmentId);


        Enrollment existingEnrollment = enrollmentOptional.orElseThrow();

        if(enrollmentRequestDTO.getCompletionStatus() != null)
        {
            existingEnrollment.setCompletionStatus(enrollmentRequestDTO.getCompletionStatus());
        }

        return enrollmentRepository.save(existingEnrollment);
    }
}
