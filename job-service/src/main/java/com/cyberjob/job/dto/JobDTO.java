package com.cyberjob.job.dto;

import java.util.Set;

import com.cyberjob.job.entity.Skills;

import lombok.Data;

@Data
public class JobDTO {
    private Long job_id;

    private String job_name;

    private String company_name;

    private String job_role;

    private String location;

    private Integer salary;

    private Integer vacancy;

    private String requirements_experience;

    private Set<Skills> requirements_skills;
}
