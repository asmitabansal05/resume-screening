package com.asmita.resume_screening.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.asmita.resume_screening.entity.Job;
import com.asmita.resume_screening.service.JobService;

@RestController
@RequestMapping("/jobs")

public class JobController {

    @Autowired
    private JobService service;

    @PostMapping
    public Job addJob(@RequestBody Job job){
        return service.saveJob(job);
    }

    @GetMapping
    public List<Job> getJobs(){
        return service.getAllJobs();
    }
}