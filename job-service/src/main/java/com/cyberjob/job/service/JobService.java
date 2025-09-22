package com.cyberjob.job.service;

import java.util.List;

import com.cyberjob.job.dto.JobDTO;
import com.cyberjob.job.dto.JobRequestDTO;

public interface JobService {
    
    JobDTO createJob(JobRequestDTO request);
    List<JobDTO> getAlljobs();
    void deleteJob(Long id);
    JobDTO updateJob(Long id, JobRequestDTO requestDTO);
}
