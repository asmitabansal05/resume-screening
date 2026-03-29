package com.asmita.resume_screening.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.asmita.resume_screening.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {

}