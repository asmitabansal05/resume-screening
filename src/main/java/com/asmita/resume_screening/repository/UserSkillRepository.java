package com.asmita.resume_screening.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.asmita.resume_screening.entity.UserSkill;

public interface UserSkillRepository extends JpaRepository<UserSkill, Long> {

}