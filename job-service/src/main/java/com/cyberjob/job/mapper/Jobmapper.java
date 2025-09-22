package com.cyberjob.job.mapper;

import com.cyberjob.job.dto.JobDTO;
import com.cyberjob.job.dto.JobRequestDTO;
import com.cyberjob.job.entity.Job;

public class Jobmapper {
    
    public static JobDTO toDTO(Job request){
        JobDTO dto = new JobDTO();
        dto.setJob_id(request.getJob_id());
        dto.setCompany_name(request.getCompany_name());
        dto.setJob_name(request.getJob_name());
        dto.setJob_role(request.getJob_role());
        dto.setLocation(request.getLocation());
        dto.setRequirements_experience(request.getRequirements_experience());
        dto.setRequirements_skills(request.getRequirements_skills());
        dto.setSalary(request.getSalary());
        dto.setVacancy(request.getVacancy());
        return dto;
    }

    public static Job toEntity(JobRequestDTO request){
        Job job = new Job();
        job.setJob_id(request.getJob_id());
        job.setCompany_name(request.getCompany_name());
        job.setJob_name(request.getJob_name());
        job.setJob_role(request.getJob_role());
        job.setLocation(request.getLocation());
        job.setRequirements_experience(request.getRequirements_experience());
        job.setRequirements_skills(request.getRequirements_skills());
        job.setSalary(request.getSalary());
        job.setVacancy(request.getVacancy());
        return job;
    }
}
