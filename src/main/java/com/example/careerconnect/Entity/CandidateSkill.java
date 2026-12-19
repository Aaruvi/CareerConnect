package com.example.careerconnect.Entity;


import jakarta.persistence.*;

@Entity
@Table(
    name = "candidate_skills",
    uniqueConstraints = @UniqueConstraint(
        columnNames = {"candidate_id", "skill_id"}
    )
)
public class CandidateSkill {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "candidate_skill_id")
    private Long candidateSkillId;

    @ManyToOne
    @JoinColumn(name = "candidate_id", nullable = false)
    private CandidateProfile candidate;

    @ManyToOne
    @JoinColumn(name = "skill_id", nullable = false)
    private Skill skill;

    private String proficiency;

    public CandidateSkill() {}

    public Long getCandidateSkillId() { return candidateSkillId; }
    public void setCandidateSkillId(Long candidateSkillId) { this.candidateSkillId = candidateSkillId; }

    public CandidateProfile getCandidate() { return candidate; }
    public void setCandidate(CandidateProfile candidate) { this.candidate = candidate; }

    public Skill getSkill() { return skill; }
    public void setSkill(Skill skill) { this.skill = skill; }

    public String getProficiency() { return proficiency; }
    public void setProficiency(String proficiency) { this.proficiency = proficiency; }
}

