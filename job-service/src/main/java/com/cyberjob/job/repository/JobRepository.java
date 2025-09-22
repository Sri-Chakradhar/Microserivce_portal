package com.cyberjob.job.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cyberjob.job.entity.Job;

public interface JobRepository extends JpaRepository<Job,Long>{
    Optional<Job> findByName(String name);
    Optional<Job> findBySalary(String salary);
    Optional<Job> findByLocation(String location);
    Optional<Job> findByJobRole(String job_role);
    Optional<Job> findByExperience(String experience);
}
