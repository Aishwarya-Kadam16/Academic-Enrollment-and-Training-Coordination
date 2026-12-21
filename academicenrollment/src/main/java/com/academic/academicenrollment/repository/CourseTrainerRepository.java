package com.academic.academicenrollment.repository;

import com.academic.academicenrollment.entity.CourseTrainer;
import com.academic.academicenrollment.entity.CourseTrainerId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface CourseTrainerRepository extends JpaRepository<CourseTrainer, CourseTrainerId>
{
    List<CourseTrainer> findByCourse_CourseId(Integer courseId);
}
