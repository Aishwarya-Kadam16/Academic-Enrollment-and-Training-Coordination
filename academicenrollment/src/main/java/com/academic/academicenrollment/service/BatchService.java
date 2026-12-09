package com.academic.academicenrollment.service;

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

    public Batch createBatch(Batch batch, Integer courseId)
    {
        Course course = courseRepository.findById(courseId).orElseThrow();
        batch.setCourse(course);
        batch.setBatchStatus("UPCOMING");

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

    public Batch updateBatchFields(Batch batch, Integer batchId)
    {
        Optional<Batch > optionalBatch;
        optionalBatch = batchRepository.findById(batchId);

        Batch existingBatch = optionalBatch.orElseThrow();

        if(existingBatch.getBatchStatus().equals("UPCOMING"))
        {
            if(batch.getStartDate() != null)
            {
                existingBatch.setStartDate(batch.getStartDate());
            }

            if(batch.getEndDate() != null)
            {
                existingBatch.setEndDate(batch.getEndDate());
            }

            if(batch.getBatchSlot() != null)
            {
                existingBatch.setBatchSlot(batch.getBatchSlot());
            }

            if(batch.getMaximumSeatCapacity() != null)
            {
                existingBatch.setMaximumSeatCapacity(batch.getMaximumSeatCapacity());
            }
        }

        if(existingBatch.getBatchStatus().equals("ONGOING"))
        {
            if(batch.getEndDate() != null)
            {
                existingBatch.setEndDate(batch.getEndDate());
            }

            if(batch.getStartTime() != null)
            {
                existingBatch.setStartTime(batch.getStartTime());
            }

            if(batch.getEndTime() != null)
            {
                existingBatch.setEndTime(batch.getEndTime());
            }

            if(batch.getBatchSlot() != null)
            {
                existingBatch.setBatchSlot(batch.getBatchSlot());
            }

            if(batch.getMaximumSeatCapacity() != null)
            {
                existingBatch.setMaximumSeatCapacity(batch.getMaximumSeatCapacity());
            }

        }

        if(existingBatch.getBatchStatus().equals("CANCELLED") )
        {
            existingBatch.setBatchStatus("UPCOMING");
            if(batch.getStartTime() != null)
            {
                existingBatch.setStartTime(batch.getStartTime());
            }

            if(batch.getEndTime() != null)
            {
                existingBatch.setEndTime(batch.getEndTime()) ;
            }

            if(batch.getStartDate() != null)
            {
                existingBatch.setStartDate(batch.getStartDate());
            }

            if(batch.getEndDate() != null)
            {
                existingBatch.setEndDate(batch.getEndDate());
            }

            if(batch.getBatchSlot() != null)
            {
                existingBatch.setBatchSlot(batch.getBatchSlot());
            }

            if(batch.getMaximumSeatCapacity() != null)
            {
                existingBatch.setMaximumSeatCapacity(batch.getMaximumSeatCapacity());
            }
        }

        return batchRepository.save(existingBatch);
    }
}
