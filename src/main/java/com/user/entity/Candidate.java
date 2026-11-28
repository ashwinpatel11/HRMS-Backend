package com.user.entity;

import jakarta.persistence.Entity;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
public class Candidate extends BaseEntity {

    private String name;
    private String email;
    private String phone;
    private String position;
    private String experience;
    private String status;
    private boolean isActive;


}