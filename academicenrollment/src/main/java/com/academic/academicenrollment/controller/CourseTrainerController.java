package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.entity.CourseTrainer;
import com.academic.academicenrollment.service.CourseTrainerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/coursetrainer")
public class CourseTrainerController
{
    private final CourseTrainerService courseTrainerService;

    public CourseTrainerController(CourseTrainerService courseTrainerService)
    {
        this.courseTrainerService = courseTrainerService;
    }

    @PostMapping("/post/{courseId}/{trainerId}")
    public ResponseEntity<CourseTrainer> assignTrainer(@PathVariable Integer courseId,
                                                       @PathVariable Integer trainerId)
    {
        CourseTrainer courseTrainer = courseTrainerService.assignTrainer(courseId,trainerId);

        return ResponseEntity.status(HttpStatus.CREATED).body(courseTrainer);
    }

    @GetMapping("/get/{courseId}")
    public ResponseEntity<List<CourseTrainer>> findAllTrainers(@PathVariable Integer courseId)
    {
        List<CourseTrainer> courseTrainerList = courseTrainerService.findAllTrainers(courseId);
        return ResponseEntity.status(HttpStatus.OK).body(courseTrainerList);
    }

    @DeleteMapping("/delete/{courseId}/{trainerId}")
    public ResponseEntity<Void> removeTrainer(@PathVariable Integer courseId,
                                              @PathVariable Integer trainerId)
    {
        courseTrainerService.removeTrainer(courseId,trainerId);
        return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
    }
}
