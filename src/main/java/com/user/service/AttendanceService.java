package com.user.service;


import com.user.dto.AttendanceLocationDto;
import com.user.entity.Attendance;
import com.user.entity.User;
import com.user.enums.Message;
import com.user.repository.AttendanceRepository;
import com.user.exception.CustomException;
import com.user.jwt.CommonUtil;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;

@Service
@AllArgsConstructor
public class AttendanceService {

    private final AttendanceRepository attendanceRepository;
    private final CommonUtil commonUtil;

    public String signIn(AttendanceLocationDto location) {
        User loggedInUser = commonUtil.getLoggedInUser();
        Attendance attendance1 = attendanceRepository.findByEmpIdAndLocalDate(loggedInUser.getId(), LocalDate.now());
        if (attendance1 != null) {
            throw new CustomException(Message.You_are_Already_SingIn.name());
        }
        ZoneId indiaZone = ZoneId.of("Asia/Kolkata");
        Attendance attendance = new Attendance();
        attendance.setEmpId(loggedInUser.getId());
        attendance.setLocalDate(LocalDate.now(indiaZone));
        attendance.setInTime(LocalDateTime.now(indiaZone).format(DateTimeFormatter.ofPattern("HH:mm")));
        attendance.setStatus("PRESENT");
        attendance.setLatitude(location.latitude());
        attendance.setLongitude(location.longitude());
        attendanceRepository.save(attendance);
        return Message.Attendance_Signed_In.name();
    }

    public String signOut() {
        User loggedInUser = commonUtil.getLoggedInUser();
        ZoneId indiaZone = ZoneId.of("Asia/Kolkata");
        Attendance attendance = attendanceRepository.findByEmpIdAndLocalDate(loggedInUser.getId(), LocalDate.now());
        if (attendance.getOutTime() != null) {
            throw new CustomException(Message.You_are_Already_SingIn.name());
        }
        attendance.setOutTime(LocalDateTime.now(indiaZone).format(DateTimeFormatter.ofPattern("HH:mm")));
        Duration duration = Duration.between(attendance.getCreatedAt(), LocalDateTime.now());
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;
        attendance.setTotalHrs(hours + ":" + minutes);
        attendanceRepository.save(attendance);
        return Message.Attendance_Signed_Out.name();

    }

    public Attendance getTodayAttendance() {
        User loggedInUser = commonUtil.getLoggedInUser();
        Attendance attendance = attendanceRepository.findByEmpIdAndLocalDate(loggedInUser.getId(), LocalDate.now());
        return attendance;
    }


    public List<Attendance> getMonthlyAttendance() {
        User loggedInUser = commonUtil.getLoggedInUser();
        LocalDate startDate = LocalDate.now().withDayOfMonth(1);
        LocalDate endDate = LocalDate.now();
        return attendanceRepository.findByEmpIdAndLocalDateBetween(loggedInUser.getId(), startDate, endDate);
    }
}