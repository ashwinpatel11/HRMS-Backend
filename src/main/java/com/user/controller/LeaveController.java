package com.user.controller;

import com.user.dto.LeaveDto;
import com.user.dto.LeaveResponseDto;
import com.user.entity.Leave;
import com.user.enums.LeaveStatus;
import com.user.service.LeaveService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/leave")
@AllArgsConstructor
public class LeaveController {

    private final LeaveService leaveService;

    @PostMapping
    public ResponseEntity<String> applyLeave(@Valid @RequestBody LeaveDto leaveDto) {
        return ResponseEntity.status(HttpStatus.CREATED).body(leaveService.applyLeave(leaveDto));
    }

    @GetMapping("/{id}")
    public ResponseEntity<Leave> getLeave(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(leaveService.getLeave(id));
    }

    @GetMapping("/action")
    public ResponseEntity<String> leaveAction(@RequestParam Long leaveId, @RequestParam LeaveStatus leaveStatus) {
        return ResponseEntity.ok(leaveService.leaveAction(leaveId, leaveStatus));
    }

    @GetMapping
    public ResponseEntity<LeaveResponseDto> getAllLeave() {
        return ResponseEntity.status(HttpStatus.OK).body(leaveService.getAllLeave());

    }
    @GetMapping("/allReq")
    public ResponseEntity<List<Leave>> getAllLeaveRequests() {
        List<Leave> leaves = leaveService.getAllLeaveRequests();
        return ResponseEntity.ok(leaves);
    }

}