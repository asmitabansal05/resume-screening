package com.asmita.resume_screening.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.asmita.resume_screening.entity.Experience;
import com.asmita.resume_screening.repository.ExperienceRepository;

@Service
public class ExperienceService {

    @Autowired
    private ExperienceRepository repository;

    public Experience saveExperience(Experience experience){
        return repository.save(experience);
    }

    public List<Experience> getAllExperiences(){
        return repository.findAll();
    }
}