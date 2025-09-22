package com.cyberjob.job.entity;

import java.sql.Date;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import lombok.*;

@Entity
@Table(name="job")
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Job {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long job_id;

    @Column(nullable = false)
    private String job_name;

    @Column(nullable = false)
    private String company_name;

    @Column(nullable = false)
    private String job_role;

    @Column
    private String location;

    @Column
    private Integer salary;

    @Column
    private Integer vacancy;

    @Column
    private String requirements_experience;

    @ManyToMany
    @JoinTable(
        name = "skills",
        joinColumns = @JoinColumn(name = "job_id"),
        inverseJoinColumns = @JoinColumn(name = "skill_id")
    )
    private Set<Skills> requirements_skills = new HashSet<>();

    @Column
    private String published_by;

    @Column
    private Long publisher_id;

    @Column
    private Date published_at;

    @Column
    private Boolean active;
}
