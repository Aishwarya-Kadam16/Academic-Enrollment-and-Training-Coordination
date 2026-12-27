package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.dto.FeedbackAndIssueReportingRequestDTO;
import com.academic.academicenrollment.dto.FeedbackAndIssueReportingResponseDTO;
import com.academic.academicenrollment.entity.FeedbackAndIssueReporting;
import com.academic.academicenrollment.service.FeedbackAndIssueReportingService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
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
    public ResponseEntity<FeedbackAndIssueReportingResponseDTO> createFeedback(@Valid  @RequestBody FeedbackAndIssueReportingRequestDTO feedbackAndIssueReportingRequestDTO,
                                                                    @PathVariable Integer studentId,
                                                                    @PathVariable Integer batchId)
    {
        FeedbackAndIssueReporting feedbackAndIssueReporting1 = feedbackAndIssueReportingService.createFeedback(feedbackAndIssueReportingRequestDTO,
                studentId,batchId);

        FeedbackAndIssueReportingResponseDTO feedbackAndIssueReportingResponseDTO = new FeedbackAndIssueReportingResponseDTO(
                feedbackAndIssueReporting1.getFeedbackId(),feedbackAndIssueReporting1.getFeedback(),
                feedbackAndIssueReporting1.getIssueDescription(),feedbackAndIssueReporting1.getSubmissionDate(),
                feedbackAndIssueReporting1.getStatus(),feedbackAndIssueReporting1.getStudent(),
                feedbackAndIssueReporting1.getBatch()
        );
        return ResponseEntity.status(HttpStatus.CREATED).body(feedbackAndIssueReportingResponseDTO);
    }

    @GetMapping("/getall")
    public ResponseEntity<List<FeedbackAndIssueReportingResponseDTO>> findAllFeedback()
    {
        List<FeedbackAndIssueReporting> feedbackAndIssueReportingList = feedbackAndIssueReportingService.findAllFeedbacks();

        List<FeedbackAndIssueReportingResponseDTO > feedbackAndIssueReportingResponseDTOS = new ArrayList<>();

        for(FeedbackAndIssueReporting feedbackAndIssueReporting : feedbackAndIssueReportingList)
        {
            FeedbackAndIssueReportingResponseDTO feedbackAndIssueReportingResponseDTO = new FeedbackAndIssueReportingResponseDTO(
                    feedbackAndIssueReporting.getFeedbackId(),feedbackAndIssueReporting.getFeedback(),
                    feedbackAndIssueReporting.getIssueDescription(),feedbackAndIssueReporting.getSubmissionDate(),
                    feedbackAndIssueReporting.getStatus(),feedbackAndIssueReporting.getStudent(),
                    feedbackAndIssueReporting.getBatch()
            );

            feedbackAndIssueReportingResponseDTOS.add(feedbackAndIssueReportingResponseDTO);
        }
        return ResponseEntity.status(HttpStatus.OK).body(feedbackAndIssueReportingResponseDTOS);
    }

    @GetMapping("/get/{feedbackId}")
    public ResponseEntity<FeedbackAndIssueReportingResponseDTO> findFeedbackById(@PathVariable Integer feedbackId)
    {
        FeedbackAndIssueReporting feedbackAndIssueReporting = feedbackAndIssueReportingService.findFeedBackById(feedbackId).orElseThrow();

        FeedbackAndIssueReportingResponseDTO feedbackAndIssueReportingResponseDTO = new FeedbackAndIssueReportingResponseDTO(
                feedbackAndIssueReporting.getFeedbackId(),feedbackAndIssueReporting.getFeedback(),
                feedbackAndIssueReporting.getIssueDescription(),feedbackAndIssueReporting.getSubmissionDate(),
                feedbackAndIssueReporting.getStatus(),feedbackAndIssueReporting.getStudent(),
                feedbackAndIssueReporting.getBatch()
        );

        return ResponseEntity.status(HttpStatus.OK).body(feedbackAndIssueReportingResponseDTO);
    }

    @DeleteMapping("/{feedbackId}")
    public ResponseEntity<Void> deleteFeedback(@PathVariable Integer feedbackId)
    {
        feedbackAndIssueReportingService.deleteFeedback(feedbackId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }

    @PutMapping("/update/{feedbackId}")
    public ResponseEntity<FeedbackAndIssueReportingResponseDTO> updateFeedback(@Valid @RequestBody FeedbackAndIssueReportingRequestDTO feedbackAndIssueReportingRequestDTO,
                                                                    @PathVariable Integer feedbackId)
    {
        FeedbackAndIssueReporting feedbackAndIssueReporting1 = feedbackAndIssueReportingService .updateFeedback(feedbackAndIssueReportingRequestDTO,feedbackId);

        FeedbackAndIssueReportingResponseDTO feedbackAndIssueReportingResponseDTO = new FeedbackAndIssueReportingResponseDTO(
                feedbackAndIssueReporting1.getFeedbackId(),feedbackAndIssueReporting1.getFeedback(),
                feedbackAndIssueReporting1.getIssueDescription(),feedbackAndIssueReporting1.getSubmissionDate(),
                feedbackAndIssueReporting1.getStatus(),feedbackAndIssueReporting1.getStudent(),
                feedbackAndIssueReporting1.getBatch()
        );
        return ResponseEntity.status(HttpStatus.OK).body(feedbackAndIssueReportingResponseDTO);
    }

    @PatchMapping("/patch/{feedbackId}")
    public ResponseEntity<FeedbackAndIssueReportingResponseDTO> patchFeedback(@RequestBody FeedbackAndIssueReportingRequestDTO feedbackAndIssueReportingRequestDTO,
                                                                   @PathVariable Integer feedbackId)
    {
        FeedbackAndIssueReporting feedbackAndIssueReporting1 = feedbackAndIssueReportingService .patchFeedback(feedbackAndIssueReportingRequestDTO,feedbackId);

        FeedbackAndIssueReportingResponseDTO feedbackAndIssueReportingResponseDTO = new FeedbackAndIssueReportingResponseDTO(
                feedbackAndIssueReporting1.getFeedbackId(),feedbackAndIssueReporting1.getFeedback(),
                feedbackAndIssueReporting1.getIssueDescription(),feedbackAndIssueReporting1.getSubmissionDate(),
                feedbackAndIssueReporting1.getStatus(),feedbackAndIssueReporting1.getStudent(),
                feedbackAndIssueReporting1.getBatch()
        );
        return ResponseEntity.status(HttpStatus.OK).body(feedbackAndIssueReportingResponseDTO);
    }
}
