package com.asmita.resume_screening.service;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.asmita.resume_screening.entity.Application;
import com.asmita.resume_screening.repository.ApplicationRepository;

@Service
public class ApplicationService {

    @Autowired
    private ApplicationRepository repository;

    public Application saveApplication(Application application){
        return repository.save(application);
    }

    public List<Application> getAllApplications(){
        return repository.findAll();
    }
}
