package com.user.dto;

import java.util.List;

public record LeaveResponseDto(
        List<LeaveDto> leaveDtoList,
        long leaveBalance
) {
}