package com.academic.academicenrollment.service;

import com.academic.academicenrollment.dto.FeedbackAndIssueReportingRequestDTO;
import com.academic.academicenrollment.entity.Batch;
import com.academic.academicenrollment.entity.FeedbackAndIssueReporting;
import com.academic.academicenrollment.entity.Student;
import com.academic.academicenrollment.repository.BatchRepository;
import com.academic.academicenrollment.repository.FeedbackAndIssueReportingRepository;
import com.academic.academicenrollment.repository.StudentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class FeedbackAndIssueReportingService
{
    private FeedbackAndIssueReportingRepository feedbackAndIssueReportingRepository;
    private StudentRepository studentRepository;
    private BatchRepository batchRepository;

    public FeedbackAndIssueReportingService(FeedbackAndIssueReportingRepository feedbackAndIssueReportingRepository,
                                            StudentRepository studentRepository,
                                            BatchRepository batchRepository)
    {
        this.feedbackAndIssueReportingRepository = feedbackAndIssueReportingRepository;
        this.studentRepository = studentRepository;
        this.batchRepository = batchRepository;
    }

    public FeedbackAndIssueReporting createFeedback(FeedbackAndIssueReportingRequestDTO feedbackAndIssueReportingRequestDTO,
                                                    Integer studentId,
                                                    Integer batchId)
    {
        Student student = studentRepository.findById(studentId).orElseThrow();
        Batch batch = batchRepository.findById(batchId).orElseThrow();

        FeedbackAndIssueReporting feedbackAndIssueReporting = new FeedbackAndIssueReporting();
        feedbackAndIssueReporting.setFeedback(feedbackAndIssueReportingRequestDTO.getFeedback());
        feedbackAndIssueReporting.setIssueDescription(feedbackAndIssueReportingRequestDTO.getIssueDescription());
        feedbackAndIssueReporting.setSubmissionDate(LocalDate.now());
        feedbackAndIssueReporting.setStatus("PENDING");
        feedbackAndIssueReporting.setStudent(student);
        feedbackAndIssueReporting.setBatch(batch);
        feedbackAndIssueReportingRepository.save(feedbackAndIssueReporting);
        return feedbackAndIssueReporting;
    }

    public List<FeedbackAndIssueReporting> findAllFeedbacks()
    {
        return feedbackAndIssueReportingRepository.findAll();
    }

    public Optional<FeedbackAndIssueReporting> findFeedBackById(Integer feedbackId)
    {
        Optional<FeedbackAndIssueReporting> feedbackAndIssueReporting = feedbackAndIssueReportingRepository.findById(feedbackId);
        return feedbackAndIssueReporting;
    }

    public void deleteFeedback(Integer feedbackId)
    {
        feedbackAndIssueReportingRepository.deleteById(feedbackId);
    }

    public FeedbackAndIssueReporting updateFeedback(FeedbackAndIssueReportingRequestDTO feedbackAndIssueReportingRequestDTO,
                                                    Integer feedbackId)
    {
        Optional<FeedbackAndIssueReporting> optionalFeedbackAndIssueReporting = feedbackAndIssueReportingRepository.findById(feedbackId);

        FeedbackAndIssueReporting existingFeedback = optionalFeedbackAndIssueReporting.orElseThrow();

        existingFeedback.setFeedback(feedbackAndIssueReportingRequestDTO.getFeedback());
        existingFeedback.setIssueDescription(feedbackAndIssueReportingRequestDTO.getIssueDescription());

        return feedbackAndIssueReportingRepository.save(existingFeedback);
    }

    public FeedbackAndIssueReporting patchFeedback(FeedbackAndIssueReportingRequestDTO feedbackAndIssueReportingRequestDTO,
                                                    Integer feedbackId)
    {
        Optional<FeedbackAndIssueReporting> optionalFeedbackAndIssueReporting = feedbackAndIssueReportingRepository.findById(feedbackId);

        FeedbackAndIssueReporting existingFeedback = optionalFeedbackAndIssueReporting.orElseThrow();

        if(feedbackAndIssueReportingRequestDTO.getFeedback() != null)
        {
            existingFeedback.setFeedback(feedbackAndIssueReportingRequestDTO.getFeedback());
        }

        if(feedbackAndIssueReportingRequestDTO.getIssueDescription() != null)
        {
            existingFeedback.setIssueDescription(feedbackAndIssueReportingRequestDTO.getIssueDescription());
        }

        return feedbackAndIssueReportingRepository.save(existingFeedback);
    }


}
