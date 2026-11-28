package com.user.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
public class RecruitmentJob extends BaseEntity {

    @Column(nullable = false)
    private String title;
    private String department;
    private String location;
    private String type;
    private String experience;
    private Integer openings;
    private String status;
    private boolean isActive;


}