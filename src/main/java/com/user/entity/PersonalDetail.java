package com.user.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
public class PersonalDetail extends BaseEntity {

    @OneToOne
    @JoinColumn(name = "user_id", nullable = false, unique = true)
    private User user;

    private String bloodGroup;

    private LocalDate dateOfBirth;

    private String nationality;

    private String maritalStatus;

    private LocalDate marriageDate;

    private String spouse;

    private String religion;

    private boolean physicallyChallenged;

    private String height;

    private String weight;

    private String identificationMark;

    private String hobby;

    private String caste;

    private String degree;

    private String educationDuration;

    private String institute;

    private String grade;

    private String highestQualification;

    private LocalDate joiningDate;

    private String department;

    private String reportingManager;

    private String assetName;

    private String assetNumber;

    private LocalDate assetAssignedDate;

    private String assetStatus;

    private String street;
    private String city;
    private String state;
    private String country;
}