package com.cyberjob.job.service.Impl;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;
import java.util.stream.Collectors;

import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;

import com.cyberjob.job.dto.JobDTO;
import com.cyberjob.job.dto.JobRequestDTO;
import com.cyberjob.job.entity.Job;
import com.cyberjob.job.mapper.Jobmapper;
import com.cyberjob.job.repository.JobRepository;
import com.cyberjob.job.service.JobService;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class JobServiceImpl implements JobService {

    private final JobRepository jobRepository;

    @Override
    public JobDTO createJob(JobRequestDTO request){
        Job job = Jobmapper.toEntity(request);
        Job saved = jobRepository.save(job);
        return Jobmapper.toDTO(saved);
    }

    @Override
    public List<JobDTO> getAlljobs(){
        return jobRepository.findAll()
                .stream()
                .map(Jobmapper::toDTO)
                .collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void deleteJob(Long id) {
        try {
            jobRepository.deleteById(id);
        } catch (IllegalArgumentException e) {
            throw new RuntimeException("Invalid ID provided for deletion", e);
        } catch (DataIntegrityViolationException e) {
            throw new RuntimeException("Cannot delete job. It is referenced by other records.", e);
        }
    }

    @Override
    public JobDTO updateJob(Long id,JobRequestDTO requestDTO){
        Optional<Job> existingJob = jobRepository.findById(id);
        if(existingJob.isPresent()){
            Job updatedJob = Jobmapper.toEntity(requestDTO);
            jobRepository.save(updatedJob);
            return Jobmapper.toDTO(updatedJob);
        } else {
            throw new NoSuchElementException("Job not found with ID: " + requestDTO.getJob_id());
        }
    }

}
