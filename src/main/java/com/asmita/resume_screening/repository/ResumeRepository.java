package com.asmita.resume_screening.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.asmita.resume_screening.entity.Resume;

public interface ResumeRepository extends JpaRepository<Resume, Long> {

}