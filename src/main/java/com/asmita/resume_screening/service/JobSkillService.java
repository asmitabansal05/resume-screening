package com.asmita.resume_screening.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.asmita.resume_screening.entity.JobSkill;
import com.asmita.resume_screening.repository.JobSkillRepository;

@Service
public class JobSkillService {

    @Autowired
    private JobSkillRepository repository;

    public JobSkill saveJobSkill(JobSkill jobSkill){
        return repository.save(jobSkill);
    }

    public List<JobSkill> getAllJobSkills(){
        return repository.findAll();
    }
}
