package com.asmita.resume_screening.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.asmita.resume_screening.entity.Experience;

public interface ExperienceRepository extends JpaRepository<Experience, Long> {

}