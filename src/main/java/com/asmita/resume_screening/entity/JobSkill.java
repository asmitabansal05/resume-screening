package com.asmita.resume_screening.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "JOB_SKILLS")
public class JobSkill {

    @Id
    private Long job_skill_id;

    private Long job_id;
    private Long skill_id;
    private String importance;

    public JobSkill(){}

    public Long getJob_skill_id() {
        return job_skill_id;
    }

    public void setJob_skill_id(Long job_skill_id) {
        this.job_skill_id = job_skill_id;
    }

    public Long getJob_id() {
        return job_id;
    }

    public void setJob_id(Long job_id) {
        this.job_id = job_id;
    }

    public Long getSkill_id() {
        return skill_id;
    }

    public void setSkill_id(Long skill_id) {
        this.skill_id = skill_id;
    }

    public String getImportance() {
        return importance;
    }

    public void setImportance(String importance) {
        this.importance = importance;
    }
}