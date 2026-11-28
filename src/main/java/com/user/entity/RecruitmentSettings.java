package com.user.entity;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class RecruitmentSettings extends BaseEntity {

    private long userId;
    private boolean emailNotification;
    private boolean interviewReminder;
    private boolean candidateNotification;
    private boolean autoReject;
    private String defaultJobType;
    private String defaultLocation;
    private String defaultExperience;

}