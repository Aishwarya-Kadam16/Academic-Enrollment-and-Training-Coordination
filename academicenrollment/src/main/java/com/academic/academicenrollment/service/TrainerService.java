package com.academic.academicenrollment.service;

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

    public Trainer registerTrainer(Trainer trainer)
    {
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

    public Trainer updateTrainer(Trainer trainer, Integer trainerId)
    {
        Optional<Trainer> optionalTrainer = trainerRepository.findById(trainerId);

        Trainer existingTrainer = optionalTrainer.orElseThrow();

        existingTrainer.setTrainerName(trainer.getTrainerName());
        existingTrainer.setPhoneNumber(trainer.getPhoneNumber());
        existingTrainer.setEmail(trainer.getEmail());
        existingTrainer.setEducationBackground(trainer.getEducationBackground());
        existingTrainer.setJoiningDate(trainer.getJoiningDate());
        existingTrainer.setPreviousWorkExperience(trainer.getPreviousWorkExperience());

        return trainerRepository.save(existingTrainer);
    }

    public Trainer patchTrainer(Trainer trainer, Integer trainerId)
    {
        Optional<Trainer> optionalTrainer = trainerRepository.findById(trainerId);

        Trainer existingTrainer = optionalTrainer.orElseThrow();

        if(trainer.getTrainerName()!= null)
        {
            existingTrainer.setTrainerName(trainer.getTrainerName());
        }

        if(trainer.getPhoneNumber() != null)
        {
            existingTrainer.setPhoneNumber(trainer.getPhoneNumber());
        }

        if(trainer.getEmail() != null)
        {
            existingTrainer.setEmail(trainer.getEmail());
        }

        if(trainer.getEducationBackground() != null)
        {
            existingTrainer.setEducationBackground(trainer.getEducationBackground());
        }

        if(trainer.getJoiningDate() != null)
        {
            existingTrainer.setJoiningDate(trainer.getJoiningDate());
        }

        if(trainer.getPreviousWorkExperience() != null)
        {
            existingTrainer.setPreviousWorkExperience(trainer.getPreviousWorkExperience());
        }

        return trainerRepository.save(existingTrainer);
    }


}
