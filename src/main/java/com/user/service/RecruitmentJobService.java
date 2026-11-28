package com.user.service;


import com.user.entity.RecruitmentJob;
import com.user.entity.User;
import com.user.jwt.CommonUtil;
import com.user.repository.RecruitmentJobRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@AllArgsConstructor
@Service
public class RecruitmentJobService {

    private final RecruitmentJobRepository jobRepository;
    private final CommonUtil commonUtil;

    public RecruitmentJob addJob(RecruitmentJob job) {
        User loggedInUser = commonUtil.getLoggedInUser();
        if (job.getStatus() == null || job.getStatus().trim().isEmpty()) {
            job.setStatus("Open");
        }
        job.setActive(true);
        job.setCreatedBy(loggedInUser.getId());
        return jobRepository.save(job);
    }

    public List<RecruitmentJob> getAllJobs() {
        List<RecruitmentJob> jobs = jobRepository.findActiveJobs();
        return jobs;
    }

    public RecruitmentJob getJobById(Long id) {
        return jobRepository.findById(id).orElseThrow(() -> new RuntimeException("Job not found with id: " + id));
    }

    public void deleteJob(Long id) {
        RecruitmentJob job = getJobById(id);
        job.setActive(false);
        jobRepository.save(job);
    }


    public List<RecruitmentJob> getOpenJobs() {
        return jobRepository.findByStatus("Open");
    }

}
