package com.academic.academicenrollment.service;

import com.academic.academicenrollment.entity.Batch;
import com.academic.academicenrollment.entity.FeedbackAndIssueReporting;
import com.academic.academicenrollment.entity.Student;
import com.academic.academicenrollment.repository.BatchRepository;
import com.academic.academicenrollment.repository.FeedbackAndIssueReportingRepository;
import com.academic.academicenrollment.repository.StudentRepository;
import org.springframework.stereotype.Service;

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

    public FeedbackAndIssueReporting createFeedback(FeedbackAndIssueReporting feedbackAndIssueReporting,
                                                    Integer studentId,
                                                    Integer batchId)
    {
        Student student = studentRepository.findById(studentId).orElseThrow();
        Batch batch = batchRepository.findById(batchId).orElseThrow();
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

    public FeedbackAndIssueReporting updateFeedback(FeedbackAndIssueReporting feedbackAndIssueReporting,
                                                    Integer feedbackId)
    {
        Optional<FeedbackAndIssueReporting> optionalFeedbackAndIssueReporting = feedbackAndIssueReportingRepository.findById(feedbackId);

        FeedbackAndIssueReporting existingFeedback = optionalFeedbackAndIssueReporting.orElseThrow();

        existingFeedback.setFeedback(feedbackAndIssueReporting.getFeedback());
        existingFeedback.setIssueDescription(feedbackAndIssueReporting.getIssueDescription());
        existingFeedback.setSubmissionDate(feedbackAndIssueReporting.getSubmissionDate());
        existingFeedback.setStatus(feedbackAndIssueReporting.getStatus());

        return feedbackAndIssueReportingRepository.save(existingFeedback);
    }

    public FeedbackAndIssueReporting patchFeedback(FeedbackAndIssueReporting feedbackAndIssueReporting,
                                                    Integer feedbackId)
    {
        Optional<FeedbackAndIssueReporting> optionalFeedbackAndIssueReporting = feedbackAndIssueReportingRepository.findById(feedbackId);

        FeedbackAndIssueReporting existingFeedback = optionalFeedbackAndIssueReporting.orElseThrow();

        if(feedbackAndIssueReporting.getFeedback() != null)
        {
            existingFeedback.setFeedback(feedbackAndIssueReporting.getFeedback());
        }

        if(feedbackAndIssueReporting.getIssueDescription() != null)
        {
            existingFeedback.setIssueDescription(feedbackAndIssueReporting.getIssueDescription());
        }

        if(feedbackAndIssueReporting.getSubmissionDate() != null)
        {
            existingFeedback.setSubmissionDate(feedbackAndIssueReporting.getSubmissionDate());
        }

        if(feedbackAndIssueReporting.getStatus() != null)
        {
            existingFeedback.setStatus(feedbackAndIssueReporting.getStatus());
        }

        return feedbackAndIssueReportingRepository.save(existingFeedback);
    }


}
