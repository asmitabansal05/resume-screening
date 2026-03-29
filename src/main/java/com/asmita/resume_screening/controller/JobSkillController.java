package com.asmita.resume_screening.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.asmita.resume_screening.entity.JobSkill;
import com.asmita.resume_screening.service.JobSkillService;

@RestController
@RequestMapping("/job-skills")
public class JobSkillController {

    @Autowired
    private JobSkillService service;

    @PostMapping
    public JobSkill addJobSkill(@RequestBody JobSkill jobSkill){
        return service.saveJobSkill(jobSkill);
    }

    @GetMapping
    public List<JobSkill> getJobSkills(){
        return service.getAllJobSkills();
    }
}
