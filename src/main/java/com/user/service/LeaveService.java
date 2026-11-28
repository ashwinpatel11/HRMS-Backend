package com.user.service;

import com.user.dto.LeaveDto;
import com.user.dto.LeaveResponseDto;
import com.user.entity.Leave;
import com.user.entity.User;
import com.user.enums.LeaveStatus;
import com.user.enums.Message;
import com.user.enums.UserRole;
import com.user.exception.CustomException;
import com.user.jwt.CommonUtil;
import com.user.repository.LeaveRepository;
import com.user.repository.UserRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit;
import java.util.List;

@AllArgsConstructor
@Service
public class LeaveService {

    private final CommonUtil commonUtil;
    private final LeaveRepository leaveRepository;
    private final UserRepository userRepository;

    public String applyLeave(LeaveDto leaveDto) {
        User loggedInUser = commonUtil.getLoggedInUser();
        if (leaveDto.startDate().isAfter(leaveDto.endDate())) {
            throw new CustomException("Start date cannot be greater than end date");
        }
        Leave leave = new Leave();
        leave.setEmpId(loggedInUser.getId());
        leave.setLeaveType(leaveDto.leaveType());
        leave.setReason(leaveDto.reason());
        leave.setStartDate(leaveDto.startDate());
        leave.setEndDate(leaveDto.endDate());
        long totalDays = ChronoUnit.DAYS.between(leaveDto.startDate(), leaveDto.endDate()) + 1;
        leave.setTotalDays(totalDays);
        leave.setLeaveStatus(LeaveStatus.PENDING);
        leaveRepository.save(leave);
        return Message.Leave_Applied_successfully.name();
    }

    public LeaveResponseDto getAllLeave() {
        User loggedInUser = commonUtil.getLoggedInUser();
        List<Leave> leaveList = leaveRepository.findByEmpId(loggedInUser.getId());
        List<LeaveDto> leaveDtoList = leaveList.stream().map(l -> new LeaveDto(l.getLeaveType(), l.getReason(), l.getStartDate(), l.getEndDate(),l.getTotalDays())).toList();
        long totalLeave = leaveList.stream().mapToLong(Leave::getTotalDays).sum();
        long leaveBalance = loggedInUser.getLeaveBalance() - totalLeave;
        return new LeaveResponseDto(leaveDtoList,leaveBalance);
    }

    public List<Leave> getAllLeaveRequests() {
        User loggedInUser = commonUtil.getLoggedInUser();
        List<Long> userIdList = userRepository.getAllUserId(loggedInUser.getId());
        List<Leave> leaveReqList = userIdList.stream().flatMap(l -> leaveRepository.findByEmpId(l).stream()).toList();
        return leaveReqList;

    }

    public Leave getLeave(Long id) {
        return leaveRepository.findById(id).get();
    }
    public String leaveAction(Long leaveId, LeaveStatus leaveStatus) {
        Leave leave = leaveRepository.findById(leaveId).orElseThrow(() -> new CustomException("Leave not found with id: " + leaveId));
        leave.setLeaveStatus(leaveStatus);
        leaveRepository.save(leave);
        return Message.Leave_Updated_successfully.name();
    }

}
