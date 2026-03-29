package com.asmita.resume_screening.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.asmita.resume_screening.entity.UserSkill;
import com.asmita.resume_screening.service.UserSkillService;

@RestController
@RequestMapping("/user-skills")
public class UserSkillController {

    @Autowired
    private UserSkillService service;

    @PostMapping
    public UserSkill addUserSkill(@RequestBody UserSkill userSkill){
        return service.saveUserSkill(userSkill);
    }

    @GetMapping
    public List<UserSkill> getUserSkills(){
        return service.getAllUserSkills();
    }
}