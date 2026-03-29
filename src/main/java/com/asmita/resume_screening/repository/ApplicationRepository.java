package com.asmita.resume_screening.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.asmita.resume_screening.entity.Application;

public interface ApplicationRepository extends JpaRepository<Application, Long> {

}