package com.academic.academicenrollment.service;

import com.academic.academicenrollment.dto.CourseRequestDTO;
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

    public Course createCourse(CourseRequestDTO courseRequestDTO )
    {
        Course course = new Course();

        course.setCourseName(courseRequestDTO.getCourseName());
        course.setDuration(courseRequestDTO.getDuration());
        course.setDescription(courseRequestDTO.getDescription());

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

    public Course updateCourseFields(CourseRequestDTO courseRequestDTO, Integer courseId)
    {
        Optional<Course > optionalCourse;
        optionalCourse = courseRepository.findById(courseId);

        Course existingCourse = optionalCourse.orElseThrow();

        if(courseRequestDTO.getCourseName() != null)
        {
            existingCourse.setCourseName(courseRequestDTO.getCourseName());
        }

        if(courseRequestDTO.getDuration() != null)
        {
            existingCourse.setDuration(courseRequestDTO.getDuration());
        }

        if(courseRequestDTO.getDescription() != null)
        {
            existingCourse.setDescription(courseRequestDTO.getDescription());
        }

        return courseRepository.save(existingCourse);
    }

}
