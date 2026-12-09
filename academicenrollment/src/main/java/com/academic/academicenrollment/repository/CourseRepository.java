package com.academic.academicenrollment.repository;

import com.academic.academicenrollment.entity.Course;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface CourseRepository extends JpaRepository<Course , Integer>
{
    public Optional<Course> findByCourseName(String courseName);
}
