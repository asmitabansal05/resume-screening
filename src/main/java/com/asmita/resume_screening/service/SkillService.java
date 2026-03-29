package com.asmita.resume_screening.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.asmita.resume_screening.entity.Skill;
import com.asmita.resume_screening.repository.SkillRepository;

@Service
public class SkillService {

    @Autowired
    private SkillRepository repository;

    public Skill saveSkill(Skill skill){
        return repository.save(skill);
    }

    public List<Skill> getAllSkills(){
        return repository.findAll();
    }
}
