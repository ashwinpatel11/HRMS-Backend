package com.user.dto;

import java.time.LocalDate;


public record PersonalDetailRequestDto(
        String bloodGroup, LocalDate dateOfBirth, String nationality,
        String maritalStatus, LocalDate marriageDate, String spouse,
        String religion, boolean physicallyChallenged, String height,
        String weight, String identificationMark, String hobby,
        String caste, String degree, String educationDuration, String institute,
        String grade, String highestQualification, LocalDate joiningDate,
        String department, String reportingManager, String assetName,
        String assetNumber, LocalDate assetAssignedDate, String assetStatus,
        String street, String city, String state, String country
) {}