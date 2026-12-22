package com.academic.academicenrollment.service;

import com.academic.academicenrollment.entity.Course;
import com.academic.academicenrollment.entity.Syllabus;
import com.academic.academicenrollment.entity.Trainer;
import com.academic.academicenrollment.repository.CourseRepository;
import com.academic.academicenrollment.repository.SyllabusRepository;
import com.academic.academicenrollment.repository.TrainerRepository;
import lombok.Setter;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Setter
@Service
public class SyllabusService
{
    private SyllabusRepository syllabusRepository;
    private CourseRepository courseRepository;
    private TrainerRepository trainerRepository;

    public SyllabusService(SyllabusRepository syllabusRepository,
                           CourseRepository courseRepository,
                           TrainerRepository trainerRepository)
    {
        this.syllabusRepository = syllabusRepository;
        this.courseRepository = courseRepository;
        this.trainerRepository = trainerRepository;
    }

    public Syllabus createSyllabus(Syllabus syllabus, Integer courseId,Integer trainerId)
    {
        Course course = courseRepository.findById(courseId).orElseThrow();
        Trainer trainer = trainerRepository.findById(trainerId).orElseThrow();

        syllabus.setCourse(course);
        syllabus.setTrainer(trainer);
        return syllabusRepository.save(syllabus);
    }

    public List<Syllabus> getAllSyllabus()
    {
        List<Syllabus> syllabusList = syllabusRepository.findAll();
        return syllabusList;
    }

    public Optional<Syllabus> getSyllabusById(Integer syllabusId)
    {
        return syllabusRepository.findById(syllabusId);
    }

    public void deleteSyllabus(Integer syllabusId)
    {
        syllabusRepository.deleteById(syllabusId);
    }

    public Syllabus updateSyllabus(Syllabus syllabus, Integer syllabusId)
    {
        Optional<Syllabus> optionalSyllabus = syllabusRepository.findById(syllabusId);

        Syllabus exisingSyllabus = optionalSyllabus.orElseThrow();

        exisingSyllabus.setTopicName(syllabus.getTopicName());
        exisingSyllabus.setTopicOrder(syllabus.getTopicOrder());

        return syllabusRepository.save(exisingSyllabus);
    }

    public Syllabus patchSyllabus(Syllabus syllabus, Integer syllabusId)
    {
        Optional<Syllabus> optionalSyllabus = syllabusRepository.findById(syllabusId);

        Syllabus exisingSyllabus = optionalSyllabus.orElseThrow();

        if(syllabus.getTopicName() != null)
        {
            exisingSyllabus.setTopicName(syllabus.getTopicName());
        }

        if(syllabus.getTopicOrder() != null)
        {
            exisingSyllabus.setTopicOrder(syllabus.getTopicOrder());
        }
        return syllabusRepository.save(exisingSyllabus);
    }
}
