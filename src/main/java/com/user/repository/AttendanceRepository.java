package com.user.repository;

import com.user.entity.Attendance;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Repository
public interface AttendanceRepository extends JpaRepository<Attendance, Long> {
    Attendance findByEmpIdAndLocalDate(Long empId, LocalDate localDate);
    List<Attendance> findByEmpIdAndLocalDateBetween(Long empId, LocalDate localDateStart, LocalDate localDateEnd);


}