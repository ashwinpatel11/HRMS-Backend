package com.user.repository;

import com.user.entity.Candidate;
import com.user.entity.RecruitmentJob;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface CandidateRepository extends JpaRepository<Candidate, Long> {

    List<Candidate> findByStatus(String status);

    List<Candidate> findByPosition(String position);

    List<Candidate> findByNameContainingIgnoreCase(String name);

    @Query("SELECT r FROM Candidate r WHERE r.isActive = true")
    List<Candidate> findActiveJobs();
}