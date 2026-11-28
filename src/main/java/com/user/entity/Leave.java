package com.user.entity;

import com.user.enums.LeaveStatus;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@Entity
@Table(name = "leave_details")
public class Leave extends BaseEntity {

    private Long empId;

    private String leaveType;

    private String reason;

    private LocalDate startDate;

    private LocalDate endDate;

    private long totalDays;

    @Column(name = "status")
    @Enumerated(EnumType.STRING)
    private LeaveStatus leaveStatus;

}