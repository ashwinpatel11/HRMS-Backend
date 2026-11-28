package com.user.controller;

import com.user.dto.AttendanceLocationDto;
import com.user.entity.Attendance;
import com.user.service.AttendanceService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/attendance")
@AllArgsConstructor
public class AttendanceController {

    private final AttendanceService attendanceService;

    @PostMapping("/signIn")
    public ResponseEntity<String> signIn(@RequestBody AttendanceLocationDto location) {
        return ResponseEntity.status(HttpStatus.CREATED).body(attendanceService.signIn(location));
    }

    @PostMapping("/signOut")
    public ResponseEntity<String> signOut() {
        return ResponseEntity.status(HttpStatus.CREATED).body(attendanceService.signOut());
    }

    @GetMapping("/today")
    public ResponseEntity<Attendance> getTodayAttendance() {
        return ResponseEntity.status(HttpStatus.OK).body(attendanceService.getTodayAttendance());
    }

    @GetMapping("/monthlyAttendance")
    public ResponseEntity<List<Attendance>> monthlyAttendance() {
        return ResponseEntity.status(HttpStatus.OK).body(attendanceService.getMonthlyAttendance());
    }
}