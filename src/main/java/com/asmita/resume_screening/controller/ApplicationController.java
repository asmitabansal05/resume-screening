package com.asmita.resume_screening.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.asmita.resume_screening.entity.Application;
import com.asmita.resume_screening.service.ApplicationService;

@RestController
@RequestMapping("/applications")
public class ApplicationController {

    @Autowired
    private ApplicationService service;

    @PostMapping
    public Application addApplication(@RequestBody Application application){
        return service.saveApplication(application);
    }

    @GetMapping
    public List<Application> getApplications(){
        return service.getAllApplications();
    }
}