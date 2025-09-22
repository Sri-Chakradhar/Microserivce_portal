package com.cyberjob.job.dto;

import java.sql.Date;
import java.util.Set;

import com.cyberjob.job.entity.Skills;

import lombok.Data;

@Data
public class JobRequestDTO {
    private Long job_id;

    private String job_name;

    private String company_name;

    private String job_role;

    private String location;

    private Integer salary;

    private Integer vacancy;

    private String requirements_experience;

    private Set<Skills> requirements_skills;

    private String published_by;

    private Date published_at;

    private Boolean active;

}
