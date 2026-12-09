package com.academic.academicenrollment.repository;

import com.academic.academicenrollment.entity.Batch;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface BatchRepository extends JpaRepository<Batch, Integer>
{
    Optional<Batch> findByBatchName(String batchName);
    List<Batch> findByBatchSlot(String batchSlot);
}
