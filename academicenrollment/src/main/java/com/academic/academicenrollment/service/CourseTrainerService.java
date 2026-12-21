package com.academic.academicenrollment.service;

import com.academic.academicenrollment.entity.Course;
import com.academic.academicenrollment.entity.CourseTrainer;
import com.academic.academicenrollment.entity.CourseTrainerId;
import com.academic.academicenrollment.entity.Trainer;
import com.academic.academicenrollment.repository.CourseRepository;
import com.academic.academicenrollment.repository.CourseTrainerRepository;
import com.academic.academicenrollment.repository.TrainerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseTrainerService
{
    private final CourseTrainerRepository courseTrainerRepository;
    private final CourseRepository courseRepository;
    private final TrainerRepository trainerRepository;

    public CourseTrainerService(CourseTrainerRepository courseTrainerRepository,
                                CourseRepository courseRepository,
                                TrainerRepository trainerRepository)
    {
        this.courseTrainerRepository = courseTrainerRepository;
        this.courseRepository = courseRepository;
        this.trainerRepository = trainerRepository;
    }

    public CourseTrainer assignTrainer(Integer courseId, Integer trainerId)
    {
        Course course = courseRepository.findById(courseId).orElseThrow();
        Trainer trainer = trainerRepository.findById(trainerId).orElseThrow();

        CourseTrainer courseTrainer = new CourseTrainer();
        courseTrainer.setCourse(course);
        courseTrainer.setTrainer(trainer);

        return courseTrainerRepository.save(courseTrainer);
    }

    public List<CourseTrainer> findAllTrainers(Integer courseId)
    {
        List<CourseTrainer> courseTrainerList = courseTrainerRepository.findByCourse_CourseId(courseId);

        return courseTrainerList;
    }

    public void removeTrainer(Integer courseId, Integer trainerId)
    {
        CourseTrainerId courseTrainerId = new CourseTrainerId();
        courseTrainerId.setCourseId(courseId);
        courseTrainerId.setTrainerId(trainerId);

        courseTrainerRepository.deleteById(courseTrainerId);
    }
}
