package com.academic.academicenrollment.service;

import com.academic.academicenrollment.dto.BatchRequestDTO;
import com.academic.academicenrollment.entity.Batch;
import com.academic.academicenrollment.entity.Course;
import com.academic.academicenrollment.repository.BatchRepository;
import com.academic.academicenrollment.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class BatchService
{
    private BatchRepository batchRepository;
    private CourseRepository courseRepository;

    public BatchService(BatchRepository batchRepository,CourseRepository courseRepository)
    {
        this.batchRepository = batchRepository;
        this.courseRepository = courseRepository;
    }

    public Batch createBatch(BatchRequestDTO batchRequestDTO, Integer courseId)
    {
        Batch batch = new Batch();
        Course course = courseRepository.findById(courseId).orElseThrow();

        batch.setBatchStatus("UPCOMING");

        batch.setBatchName(batchRequestDTO.getBatchName());
        batch.setBatchSlot(batchRequestDTO.getBatchSlot());
        batch.setStartTime(batchRequestDTO.getStartTime());
        batch.setEndTime(batchRequestDTO.getEndTime());
        batch.setStartDate(batchRequestDTO.getStartDate());
        batch.setEndDate(batchRequestDTO.getEndDate());
        batch.setMaximumSeatCapacity(batchRequestDTO.getMaximumSeatCapacity());
        batch.setSeatAvailability(batchRequestDTO.getSeatAvailability());
        batch.setFeeAmount(batchRequestDTO.getFeeAmount());
        batch.setCourse(course);
        return batchRepository.save(batch);
    }

    public List<Batch> getAllBatches()
    {
        return batchRepository.findAll();
    }

    public Optional<Batch > getBatchById(Integer batchId)
    {
        return batchRepository.findById(batchId);
    }

    public Optional<Batch > getBatchByName(String batchName)
    {
        return batchRepository.findByBatchName(batchName);
    }

    public List<Batch > getBatchBySlot(String batchSlot)
    {
        return batchRepository.findByBatchSlot(batchSlot);
    }

    public void cancelBatch(Integer batchId)
    {
        Optional<Batch > optionalBatch;
        optionalBatch = batchRepository.findById(batchId);

        Batch existingBatch = optionalBatch.orElseThrow();

        if(existingBatch.getBatchStatus().equals("UPCOMING") )
        {
            existingBatch.setBatchStatus("CANCELLED");
            batchRepository.save(existingBatch);
        }
    }

    public Batch updateBatchFields(BatchRequestDTO batchRequestDTO, Integer batchId)
    {
        Optional<Batch > optionalBatch;
        optionalBatch = batchRepository.findById(batchId);

        Batch existingBatch = optionalBatch.orElseThrow();

        if(existingBatch.getBatchStatus().equals("UPCOMING"))
        {
            if(batchRequestDTO.getStartDate() != null)
            {
                existingBatch.setStartDate(batchRequestDTO.getStartDate());
            }

            if(batchRequestDTO.getEndDate() != null)
            {
                existingBatch.setEndDate(batchRequestDTO.getEndDate());
            }

            if(batchRequestDTO.getBatchSlot() != null)
            {
                existingBatch.setBatchSlot(batchRequestDTO.getBatchSlot());
            }

            if(batchRequestDTO.getMaximumSeatCapacity() != null)
            {
                existingBatch.setMaximumSeatCapacity(batchRequestDTO.getMaximumSeatCapacity());
            }

            if(batchRequestDTO.getFeeAmount() != null)
            {
                existingBatch.setFeeAmount(batchRequestDTO.getFeeAmount());
            }
        }

        if(existingBatch.getBatchStatus().equals("ONGOING"))
        {
            if(batchRequestDTO.getEndDate() != null)
            {
                existingBatch.setEndDate(batchRequestDTO.getEndDate());
            }

            if(batchRequestDTO.getStartTime() != null)
            {
                existingBatch.setStartTime(batchRequestDTO.getStartTime());
            }

            if(batchRequestDTO.getEndTime() != null)
            {
                existingBatch.setEndTime(batchRequestDTO.getEndTime());
            }

            if(batchRequestDTO.getBatchSlot() != null)
            {
                existingBatch.setBatchSlot(batchRequestDTO.getBatchSlot());
            }

            if(batchRequestDTO.getMaximumSeatCapacity() != null)
            {
                existingBatch.setMaximumSeatCapacity(batchRequestDTO.getMaximumSeatCapacity());
            }

        }

        if(existingBatch.getBatchStatus().equals("CANCELLED") )
        {
            existingBatch.setBatchStatus("UPCOMING");
            if(batchRequestDTO.getStartTime() != null)
            {
                existingBatch.setStartTime(batchRequestDTO.getStartTime());
            }

            if(batchRequestDTO.getEndTime() != null)
            {
                existingBatch.setEndTime(batchRequestDTO.getEndTime()) ;
            }

            if(batchRequestDTO.getStartDate() != null)
            {
                existingBatch.setStartDate(batchRequestDTO.getStartDate());
            }

            if(batchRequestDTO.getEndDate() != null)
            {
                existingBatch.setEndDate(batchRequestDTO.getEndDate());
            }

            if(batchRequestDTO.getBatchSlot() != null)
            {
                existingBatch.setBatchSlot(batchRequestDTO.getBatchSlot());
            }

            if(batchRequestDTO.getMaximumSeatCapacity() != null)
            {
                existingBatch.setMaximumSeatCapacity(batchRequestDTO.getMaximumSeatCapacity());
            }
        }

        return batchRepository.save(existingBatch);
    }
}
