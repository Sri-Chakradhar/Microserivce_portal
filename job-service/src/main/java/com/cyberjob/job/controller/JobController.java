package com.cyberjob.job.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.cyberjob.job.dto.JobDTO;
import com.cyberjob.job.dto.JobRequestDTO;
import com.cyberjob.job.service.JobService;

import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.PathVariable;


@RestController
@RequestMapping("api/v1/job")
@RequiredArgsConstructor
public class JobController {

    private final JobService jobService;

    @GetMapping
    public List<JobDTO> getJobs() {
        return jobService.getAlljobs();
    }

    @PostMapping("/create")
    public JobDTO createJob(@RequestBody JobRequestDTO requestDTO) {
        return jobService.createJob(requestDTO);
    }
    
    @PostMapping("/delete")
    public void deleteJob(@RequestBody Long jobId){
        jobService.deleteJob(jobId);
    }

    @PutMapping("update/{id}")
    public JobDTO putMethodName(@PathVariable Long id, @RequestBody JobRequestDTO jobDTO) {
        return jobService.updateJob(id,jobDTO);
    }
}
