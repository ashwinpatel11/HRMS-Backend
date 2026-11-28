package com.user.controller;

import com.user.entity.RecruitmentJob;
import com.user.service.RecruitmentJobService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@AllArgsConstructor
@RestController
@RequestMapping("/jobs")
public class RecruitmentJobController {

    private final RecruitmentJobService jobService;

    @PostMapping
    public ResponseEntity<RecruitmentJob> addJob(@RequestBody RecruitmentJob job) {
        return ResponseEntity.status(HttpStatus.CREATED).body(jobService.addJob(job));
    }
    @GetMapping("/{id}")
    public ResponseEntity<RecruitmentJob> getJobById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(jobService.getJobById(id));
    }

    @GetMapping
    public ResponseEntity<List<RecruitmentJob>> getAllJobs() {
        return ResponseEntity.status(HttpStatus.OK).body(jobService.getAllJobs());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteJob(@PathVariable Long id) {jobService.deleteJob(id);
        return ResponseEntity.ok("Job deleted successfully");
    }
    @GetMapping("/status/open")
    public ResponseEntity<List<RecruitmentJob>> getOpenJobs() {
        return ResponseEntity.status(HttpStatus.OK).body(jobService.getOpenJobs());
    }
}