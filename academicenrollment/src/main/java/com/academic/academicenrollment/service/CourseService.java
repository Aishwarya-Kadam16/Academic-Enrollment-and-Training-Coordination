package com.academic.academicenrollment.service;

import com.academic.academicenrollment.entity.Course;
import com.academic.academicenrollment.repository.CourseRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CourseService
{
    private CourseRepository courseRepository;

    public CourseService(CourseRepository courseRepository)
    {
        this.courseRepository = courseRepository;
    }

    public Course createCourse(Course course )
    {
        return courseRepository.save(course);
    }

    public List<Course> getAllCourses()
    {
        return courseRepository.findAll();
    }

    public Optional<Course > getCourseById(Integer courseId)
    {
        return courseRepository.findById(courseId);
    }

    public Optional<Course > getCourseByName(String courseName)
    {
        return courseRepository.findByCourseName(courseName);
    }

    public Course updateCourseFields(Course course, Integer courseId)
    {
        Optional<Course > optionalCourse;
        optionalCourse = courseRepository.findById(courseId);

        Course existingCourse = optionalCourse.orElseThrow();

        if(course.getCourseName() != null)
        {
            existingCourse.setCourseName(course.getCourseName());
        }

        if(course.getDuration() != null)
        {
            existingCourse.setDuration(course.getDuration());
        }

        if(course.getDescription() != null)
        {
            existingCourse.setDescription(course.getDescription());
        }

        return courseRepository.save(existingCourse);
    }

}
