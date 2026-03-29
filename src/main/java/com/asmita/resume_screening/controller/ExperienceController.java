package com.asmita.resume_screening.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.asmita.resume_screening.entity.Experience;
import com.asmita.resume_screening.service.ExperienceService;

@RestController
@RequestMapping("/experience")
public class ExperienceController {

    @Autowired
    private ExperienceService service;

    @PostMapping
    public Experience addExperience(@RequestBody Experience experience){
        return service.saveExperience(experience);
    }

    @GetMapping
    public List<Experience> getExperiences(){
        return service.getAllExperiences();
    }
}
