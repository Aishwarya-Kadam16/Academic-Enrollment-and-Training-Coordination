package com.academic.academicenrollment.repository;

import com.academic.academicenrollment.entity.Enrollment;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface EnrollmentRepository extends JpaRepository<Enrollment, Integer>
{
    public List<Enrollment > findByEnrollmentStatus(String enrollmentStatus);
    public List<Enrollment> findByStudent_StudentId(Integer studentId);
    public List<Enrollment> findByBatch_BatchId(Integer batchId);
}
