package com.asmita.resume_screening.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.asmita.resume_screening.entity.UserSkill;
import com.asmita.resume_screening.repository.UserSkillRepository;

@Service
public class UserSkillService {

    @Autowired
    private UserSkillRepository repository;

    public UserSkill saveUserSkill(UserSkill userSkill){
        return repository.save(userSkill);
    }

    public List<UserSkill> getAllUserSkills(){
        return repository.findAll();
    }
}
