package com.academic.academicenrollment.repository;

import com.academic.academicenrollment.entity.BatchTrainer;
import com.academic.academicenrollment.entity.BatchTrainerId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface BatchTrainerRepository extends JpaRepository<BatchTrainer, BatchTrainerId>
{
    List<BatchTrainer> findByBatch_BatchId(Integer batchId);
}
