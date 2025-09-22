package com.cyberjob.job.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.cyberjob.job.entity.Skills;

public interface SkillsRepository extends JpaRepository<Skills, Long> {
    Optional<Skills> findBySkillName(String  name);
}