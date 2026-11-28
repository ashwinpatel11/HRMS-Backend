package com.user.repository;

import com.user.entity.RecruitmentJob;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RecruitmentJobRepository extends JpaRepository<RecruitmentJob, Long> {
    List<RecruitmentJob> findByStatus(String status);



    List<RecruitmentJob> findByDepartment(String department);

    List<RecruitmentJob> findByLocation(String location);

    @Query("SELECT r FROM RecruitmentJob r WHERE r.isActive = true")
    List<RecruitmentJob> findActiveJobs();
}
