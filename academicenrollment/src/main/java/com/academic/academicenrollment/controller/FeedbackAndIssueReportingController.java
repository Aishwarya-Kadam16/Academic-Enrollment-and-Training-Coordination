package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.entity.FeedbackAndIssueReporting;
import com.academic.academicenrollment.repository.FeedbackAndIssueReportingRepository;
import com.academic.academicenrollment.service.FeedbackAndIssueReportingService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/feedback")
public class FeedbackAndIssueReportingController
{
    private final FeedbackAndIssueReportingService feedbackAndIssueReportingService;

    public FeedbackAndIssueReportingController(FeedbackAndIssueReportingService feedbackAndIssueReportingService)
    {
        this.feedbackAndIssueReportingService = feedbackAndIssueReportingService;
    }

    @PostMapping("/post/{studentId}/{batchId}")
    public ResponseEntity<FeedbackAndIssueReporting> createFeedback(@RequestBody FeedbackAndIssueReporting feedbackAndIssueReporting,
                                                                    @PathVariable Integer studentId,
                                                                    @PathVariable Integer batchId)
    {
        FeedbackAndIssueReporting feedbackAndIssueReporting1 = feedbackAndIssueReportingService.createFeedback(feedbackAndIssueReporting,
                studentId,batchId);
        return ResponseEntity.status(HttpStatus.CREATED).body(feedbackAndIssueReporting1);
    }

    @GetMapping("/getall")
    public ResponseEntity<List<FeedbackAndIssueReporting>> findAllFeedback()
    {
        List<FeedbackAndIssueReporting> feedbackAndIssueReportingList = feedbackAndIssueReportingService.findAllFeedbacks();
        return ResponseEntity.status(HttpStatus.OK).body(feedbackAndIssueReportingList);
    }

    @GetMapping("/get/{feedbackId}")
    public ResponseEntity<FeedbackAndIssueReporting> findFeedbackById(@PathVariable Integer feedbackId)
    {
        FeedbackAndIssueReporting feedbackAndIssueReporting = feedbackAndIssueReportingService.findFeedBackById(feedbackId).orElseThrow();
        return ResponseEntity.status(HttpStatus.OK).body(feedbackAndIssueReporting);
    }

    @DeleteMapping("/{feedbackId}")
    public ResponseEntity<Void> deleteFeedback(@PathVariable Integer feedbackId)
    {
        feedbackAndIssueReportingService.deleteFeedback(feedbackId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/update/{feedbackId}")
    public ResponseEntity<FeedbackAndIssueReporting> updateFeedback(@RequestBody FeedbackAndIssueReporting feedbackAndIssueReporting,
                                                                    @PathVariable Integer feedbackId)
    {
        FeedbackAndIssueReporting feedbackAndIssueReporting1 = feedbackAndIssueReportingService .updateFeedback(feedbackAndIssueReporting,feedbackId);
        return ResponseEntity.status(HttpStatus.OK).body(feedbackAndIssueReporting1);
    }

    @PatchMapping("/patch/{feedbackId}")
    public ResponseEntity<FeedbackAndIssueReporting> patchFeedback(@RequestBody FeedbackAndIssueReporting feedbackAndIssueReporting,
                                                                   @PathVariable Integer feedbackId)
    {
        FeedbackAndIssueReporting feedbackAndIssueReporting1 = feedbackAndIssueReportingService .patchFeedback(feedbackAndIssueReporting,feedbackId);
        return ResponseEntity.status(HttpStatus.OK).body(feedbackAndIssueReporting1);
    }
}
