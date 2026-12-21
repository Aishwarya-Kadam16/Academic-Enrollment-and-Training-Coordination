package com.academic.academicenrollment.service;

import com.academic.academicenrollment.entity.Batch;
import com.academic.academicenrollment.entity.BatchTrainer;
import com.academic.academicenrollment.entity.BatchTrainerId;
import com.academic.academicenrollment.entity.Trainer;
import com.academic.academicenrollment.repository.BatchRepository;
import com.academic.academicenrollment.repository.BatchTrainerRepository;
import com.academic.academicenrollment.repository.TrainerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BatchTrainerService
{
    private final BatchTrainerRepository batchTrainerRepository;
    private final BatchRepository batchRepository;
    private final TrainerRepository trainerRepository;

    public BatchTrainerService(BatchTrainerRepository batchTrainerRepository,
                               BatchRepository batchRepository,
                               TrainerRepository trainerRepository)
    {
        this.batchTrainerRepository = batchTrainerRepository;
        this.batchRepository = batchRepository;
        this.trainerRepository = trainerRepository;
    }

    public BatchTrainer assignTrainer(Integer batchId, Integer trainerId)
    {
        Batch batch = batchRepository.findById(batchId).orElseThrow();
        Trainer trainer = trainerRepository.findById(trainerId).orElseThrow();

        BatchTrainer batchTrainer = new BatchTrainer();
        batchTrainer.setBatch(batch);
        batchTrainer.setTrainer(trainer);


        return batchTrainerRepository.save(batchTrainer);
    }

    public List<BatchTrainer> findAllTrainers(Integer batchId)
    {
        List<BatchTrainer> batchTrainers = batchTrainerRepository.findByBatch_BatchId(batchId);

        return batchTrainers;
    }

    public void removeTrainer(Integer batchId, Integer trainerId)
    {
        BatchTrainerId batchTrainerId = new BatchTrainerId();
        batchTrainerId.setBatchId(batchId);
        batchTrainerId.setTrainerId(trainerId);

        batchTrainerRepository.deleteById(batchTrainerId);

    }

}
