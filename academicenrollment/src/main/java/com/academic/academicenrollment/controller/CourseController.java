package com.academic.academicenrollment.controller;

import com.academic.academicenrollment.entity.Course;
import com.academic.academicenrollment.service.CourseService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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
    public ResponseEntity<Course> createCourse(@RequestBody Course course)
    {
        Course course1 = courseService.createCourse(course);

        return ResponseEntity.status(HttpStatus.CREATED).body(course1);
    }

    @GetMapping
    public ResponseEntity<List<Course>> getAllCourse()
    {
        List<Course> course1 = courseService.getAllCourses();

        return ResponseEntity.status(HttpStatus.OK).body(course1);
    }

    @GetMapping("/{courseId}")
    public ResponseEntity<Course > getCourseById(@PathVariable int courseId)
    {
        Course course1 = courseService.getCourseById(courseId).orElseThrow();

        return ResponseEntity.status(HttpStatus.OK).body(course1);
    }

    @GetMapping("/name/{courseName}")
    public ResponseEntity<Course > getCourseByName(@PathVariable String courseName)
    {
        Course course1 = courseService.getCourseByName(courseName).orElseThrow();
        return ResponseEntity.status(HttpStatus.OK).body(course1);
    }

    @PatchMapping("/patch/{courseId}")
    public ResponseEntity<Course> updateCourseFields(@RequestBody Course course ,
                                                     @PathVariable int courseId)
    {
        Course course1 = courseService.updateCourseFields(course,courseId);
        return ResponseEntity.status(HttpStatus.OK).body(course1);
    }


}
