package com.asmita.resume_screening.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "EXPERIENCE")
public class Experience {

    @Id
    private Long experience_id;

    private Long user_id;
    private String company;
    private String role;
    private int years;

    public Experience(){}

    public Long getExperience_id() {
        return experience_id;
    }

    public void setExperience_id(Long experience_id) {
        this.experience_id = experience_id;
    }

    public Long getUser_id() {
        return user_id;
    }

    public void setUser_id(Long user_id) {
        this.user_id = user_id;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public int getYears() {
        return years;
    }

    public void setYears(int years) {
        this.years = years;
    }
}
