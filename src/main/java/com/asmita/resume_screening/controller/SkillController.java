package com.asmita.resume_screening.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.asmita.resume_screening.entity.Skill;
import com.asmita.resume_screening.service.SkillService;

@RestController
@RequestMapping("/skills")
public class SkillController {

    @Autowired
    private SkillService service;

    @PostMapping
    public Skill addSkill(@RequestBody Skill skill){
        return service.saveSkill(skill);
    }

    @GetMapping
    public List<Skill> getSkills(){
        return service.getAllSkills();
    }
}
