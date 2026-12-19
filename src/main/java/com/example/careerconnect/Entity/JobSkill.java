package com.example.careerconnect.Entity;


import jakarta.persistence.*;

@Entity
@Table(name = "job_skills",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"job_id", "skill_id"}))
public class JobSkill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "job_skill_id")
    private Long jobSkillId;

    @ManyToOne
    @JoinColumn(name = "job_id", nullable = false)
    private Job job;

    @ManyToOne
    @JoinColumn(name = "skill_id", nullable = false)
    private Skill skill;

    public JobSkill() {}

    public Long getJobSkillId() { return jobSkillId; }
    public void setJobSkillId(Long jobSkillId) { this.jobSkillId = jobSkillId; }

    public Job getJob() { return job; }
    public void setJob(Job job) { this.job = job; }

    public Skill getSkill() { return skill; }
    public void setSkill(Skill skill) { this.skill = skill; }
}

