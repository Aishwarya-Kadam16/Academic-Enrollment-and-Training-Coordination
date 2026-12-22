package com.academic.academicenrollment.service;

import com.academic.academicenrollment.dto.SyllabusRequestDTO;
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

    public Syllabus createSyllabus(SyllabusRequestDTO syllabusRequestDTO, Integer courseId, Integer trainerId)
    {
        Syllabus syllabus = new Syllabus();
        Course course = courseRepository.findById(courseId).orElseThrow();
        Trainer trainer = trainerRepository.findById(trainerId).orElseThrow();

        syllabus.setTopicName(syllabusRequestDTO.getTopicName());
        syllabus.setTopicOrder(syllabusRequestDTO.getTopicOrder());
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

    public Syllabus updateSyllabus(SyllabusRequestDTO syllabusRequestDTO, Integer syllabusId)
    {
        Optional<Syllabus> optionalSyllabus = syllabusRepository.findById(syllabusId);

        Syllabus exisingSyllabus = optionalSyllabus.orElseThrow();

        exisingSyllabus.setTopicName(syllabusRequestDTO.getTopicName());
        exisingSyllabus.setTopicOrder(syllabusRequestDTO.getTopicOrder());

        return syllabusRepository.save(exisingSyllabus);
    }

    public Syllabus patchSyllabus(SyllabusRequestDTO syllabusRequestDTO, Integer syllabusId)
    {
        Optional<Syllabus> optionalSyllabus = syllabusRepository.findById(syllabusId);

        Syllabus exisingSyllabus = optionalSyllabus.orElseThrow();

        if(syllabusRequestDTO.getTopicName() != null)
        {
            exisingSyllabus.setTopicName(syllabusRequestDTO.getTopicName());
        }

        if(syllabusRequestDTO.getTopicOrder() != null)
        {
            exisingSyllabus.setTopicOrder(syllabusRequestDTO.getTopicOrder());
        }
        return syllabusRepository.save(exisingSyllabus);
    }
}
