package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.dto.CourseRequestDTO;
import com.academic.academicenrollment.dto.CourseResponseDTO;
import com.academic.academicenrollment.entity.Course;
import com.academic.academicenrollment.service.CourseService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/courses")
public class CourseController
{
    private CourseService courseService;

    public CourseController(CourseService courseService)
    {
        this.courseService = courseService;
    }

    @PostMapping
    public ResponseEntity<CourseResponseDTO> createCourse(@Valid @RequestBody CourseRequestDTO courseRequestDTO)
    {
        Course course1 = courseService.createCourse(courseRequestDTO);

        CourseResponseDTO courseResponseDTO = new CourseResponseDTO(course1.getCourseId(),course1.getCourseName(),
                course1.getDuration(),course1.getDescription());

        return ResponseEntity.status(HttpStatus.CREATED).body(courseResponseDTO);
    }

    @GetMapping
    public ResponseEntity<List<CourseResponseDTO>> getAllCourse()
    {
        List<Course> course1 = courseService.getAllCourses();

        List<CourseResponseDTO> courseResponseDTOS = new ArrayList<>();

        for(Course course : course1)
        {
            CourseResponseDTO courseResponseDTO = new CourseResponseDTO(course.getCourseId(),course.getCourseName(),
                    course.getDuration(),course.getDescription());
            courseResponseDTOS.add(courseResponseDTO);
        }
        return ResponseEntity.status(HttpStatus.OK).body(courseResponseDTOS);
    }

    @GetMapping("/{courseId}")
    public ResponseEntity<CourseResponseDTO > getCourseById(@PathVariable int courseId)
    {
        Course course1 = courseService.getCourseById(courseId).orElseThrow();

        CourseResponseDTO courseResponseDTO = new CourseResponseDTO(course1.getCourseId(),course1.getCourseName(),
                course1.getDuration(),course1.getDescription());

        return ResponseEntity.status(HttpStatus.OK).body(courseResponseDTO);
    }

    @GetMapping("/name/{courseName}")
    public ResponseEntity<CourseResponseDTO > getCourseByName(@PathVariable String courseName)
    {
        Course course1 = courseService.getCourseByName(courseName).orElseThrow();

        CourseResponseDTO courseResponseDTO = new CourseResponseDTO(course1.getCourseId(),course1.getCourseName(),
                course1.getDuration(),course1.getDescription());
        return ResponseEntity.status(HttpStatus.OK).body(courseResponseDTO);
    }

    @PatchMapping("/patch/{courseId}")
    public ResponseEntity<CourseResponseDTO> updateCourseFields(@Valid @RequestBody CourseRequestDTO courseRequestDTO ,
                                                     @PathVariable int courseId)
    {
        Course course1 = courseService.updateCourseFields(courseRequestDTO,courseId);

        CourseResponseDTO courseResponseDTO = new CourseResponseDTO(course1.getCourseId(),course1.getCourseName(),
                course1.getDuration(),course1.getDescription());

        return ResponseEntity.status(HttpStatus.OK).body(courseResponseDTO);
    }


}
