package com.asmita.resume_screening.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.asmita.resume_screening.entity.Job;
import com.asmita.resume_screening.repository.JobRepository;

@Service
public class JobService {

    @Autowired
    private JobRepository repository;

    public Job saveJob(Job job){
        return repository.save(job);
    }

    public List<Job> getAllJobs(){
        return repository.findAll();
    }
}