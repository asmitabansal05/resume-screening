package com.asmita.resume_screening.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "USER_SKILLS")
public class UserSkill {

    @Id
    private Long user_skill_id;

    private Long user_id;
    private Long skill_id;
    private String skill_level;

    public UserSkill(){}

    public Long getUser_skill_id() {
        return user_skill_id;
    }

    public void setUser_skill_id(Long user_skill_id) {
        this.user_skill_id = user_skill_id;
    }

    public Long getUser_id() {
        return user_id;
    }

    public void setUser_id(Long user_id) {
        this.user_id = user_id;
    }

    public Long getSkill_id() {
        return skill_id;
    }

    public void setSkill_id(Long skill_id) {
        this.skill_id = skill_id;
    }

    public String getLevel() {
        return skill_level;
    }

    public void setLevel(String skill_level) {
        this.skill_level = skill_level;
    }
}
