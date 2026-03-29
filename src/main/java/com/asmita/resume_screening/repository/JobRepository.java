package com.asmita.resume_screening.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.asmita.resume_screening.entity.Job;

public interface JobRepository extends JpaRepository<Job, Long> {

}
