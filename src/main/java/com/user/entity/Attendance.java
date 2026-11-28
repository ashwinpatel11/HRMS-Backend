package com.user.entity;

import jakarta.persistence.*;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@Entity
public class Attendance extends BaseEntity{
    private Long empId;
    private LocalDate localDate;

    private String inTime;

    private String outTime;

    private String totalHrs;

    private String status;

    private String latitude;

    private String longitude;


}