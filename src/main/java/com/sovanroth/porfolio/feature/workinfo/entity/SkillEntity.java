package com.sovanroth.porfolio.feature.workinfo.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "TBL_WORK_EXPERIENCE")
public class SkillEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "ID")
    private Long id;

    @Column(name = "SKILL_CODE", nullable = false, length = 10)
    private String skillCode;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getSkillCode() {
        return skillCode;
    }

    public void setSkillCode(String skillCode) {
        this.skillCode = skillCode;
    }
}
