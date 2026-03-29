package com.asmita.resume_screening.entity;

import jakarta.persistence.*;

@Entity
@Table(name="RESUMES")

public class Resume {

    @Id
    private Long resume_id;

    private Long user_id;
    private String resume_text;
    private String upload_date;

    public Resume(){}

    public Long getResume_id() {
        return resume_id;
    }

    public void setResume_id(Long resume_id) {
        this.resume_id = resume_id;
    }

    public Long getUser_id() {
        return user_id;
    }

    public void setUser_id(Long user_id) {
        this.user_id = user_id;
    }

    public String getResume_text() {
        return resume_text;
    }

    public void setResume_text(String resume_text) {
        this.resume_text = resume_text;
    }

    public String getUpload_date() {
        return upload_date;
    }

    public void setUpload_date(String upload_date) {
        this.upload_date = upload_date;
    }
}