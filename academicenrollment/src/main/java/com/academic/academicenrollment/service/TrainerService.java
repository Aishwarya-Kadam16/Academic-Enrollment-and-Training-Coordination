package com.academic.academicenrollment.service;

import com.academic.academicenrollment.dto.TrainerRequestDTO;
import com.academic.academicenrollment.entity.Trainer;
import com.academic.academicenrollment.repository.TrainerRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class TrainerService
{
    private TrainerRepository trainerRepository;

    public TrainerService(TrainerRepository trainerRepository)
    {
        this.trainerRepository = trainerRepository;
    }

    public Trainer registerTrainer(TrainerRequestDTO trainerRequestDTO)
    {
        Trainer trainer = new Trainer();

        trainer.setTrainerName(trainerRequestDTO.getTrainerName());
        trainer.setPhoneNumber(trainerRequestDTO.getPhoneNumber());
        trainer.setEmail(trainerRequestDTO.getEmail());
        trainer.setEducationBackground(trainerRequestDTO.getEducationBackground());
        trainer.setJoiningDate(trainerRequestDTO.getJoiningDate());
        trainer.setPreviousWorkExperience(trainerRequestDTO.getPreviousWorkExperience());
        Trainer trainer1 = trainerRepository.save(trainer);

        return trainer1;
    }

    public List<Trainer> getAllTrainers()
    {
        return trainerRepository.findAll();
    }

    public Optional<Trainer> getTrainerById(Integer trainerId)
    {
        return trainerRepository.findById(trainerId);
    }

    public List<Trainer> getTrainerByName(String trainerName)
    {
        return trainerRepository.findTrainerBytrainerName(trainerName);
    }

    public boolean existsByEmail(String email)
    {
        return trainerRepository.existsByEmail(email);
    }

    public void deleteTrainerById(Integer trainerId)
    {
        Optional<Trainer> optionalTrainer = trainerRepository.findById(trainerId);

        Trainer existingTrainer = optionalTrainer.orElseThrow();

        trainerRepository.deleteById(trainerId);

    }

    public Trainer updateTrainer(TrainerRequestDTO trainerRequestDTO, Integer trainerId)
    {
        Optional<Trainer> optionalTrainer = trainerRepository.findById(trainerId);

        Trainer existingTrainer = optionalTrainer.orElseThrow();

        existingTrainer.setTrainerName(trainerRequestDTO.getTrainerName());
        existingTrainer.setPhoneNumber(trainerRequestDTO.getPhoneNumber());
        existingTrainer.setEmail(trainerRequestDTO.getEmail());
        existingTrainer.setEducationBackground(trainerRequestDTO.getEducationBackground());
        existingTrainer.setJoiningDate(trainerRequestDTO.getJoiningDate());
        existingTrainer.setPreviousWorkExperience(trainerRequestDTO.getPreviousWorkExperience());

        return trainerRepository.save(existingTrainer);
    }

    public Trainer patchTrainer(TrainerRequestDTO trainerRequestDTO, Integer trainerId)
    {
        Optional<Trainer> optionalTrainer = trainerRepository.findById(trainerId);

        Trainer existingTrainer = optionalTrainer.orElseThrow();

        if(trainerRequestDTO.getTrainerName()!= null)
        {
            existingTrainer.setTrainerName(trainerRequestDTO.getTrainerName());
        }

        if(trainerRequestDTO.getPhoneNumber() != null)
        {
            existingTrainer.setPhoneNumber(trainerRequestDTO.getPhoneNumber());
        }

        if(trainerRequestDTO.getEmail() != null)
        {
            existingTrainer.setEmail(trainerRequestDTO.getEmail());
        }

        if(trainerRequestDTO.getEducationBackground() != null)
        {
            existingTrainer.setEducationBackground(trainerRequestDTO.getEducationBackground());
        }

        if(trainerRequestDTO.getJoiningDate() != null)
        {
            existingTrainer.setJoiningDate(trainerRequestDTO.getJoiningDate());
        }

        if(trainerRequestDTO.getPreviousWorkExperience() != null)
        {
            existingTrainer.setPreviousWorkExperience(trainerRequestDTO.getPreviousWorkExperience());
        }

        return trainerRepository.save(existingTrainer);
    }


}
