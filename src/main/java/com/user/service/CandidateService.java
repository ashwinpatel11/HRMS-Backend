package com.user.service;


import com.user.entity.Candidate;
import com.user.repository.CandidateRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class CandidateService {

    private final CandidateRepository candidateRepository;

    public List<Candidate> getAllCandidates() {
        return candidateRepository.findActiveJobs();
    }


    /* =====================================================
       GET BY ID
    ===================================================== */

    public Candidate getCandidateById(Long id) {

        return candidateRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Candidate not found with id: " + id
                        )
                );
    }


    /* =====================================================
       CREATE
    ===================================================== */

    public Candidate createCandidate(
            Candidate candidate) {

        if (candidate.getStatus() == null ||
                candidate.getStatus().trim().isEmpty()) {

            candidate.setStatus("Applied");
        }

        return candidateRepository.save(candidate);
    }


    /* =====================================================
       UPDATE
    ===================================================== */

    public Candidate updateCandidate(
            Long id,
            Candidate candidateDetails) {

        Candidate candidate =
                getCandidateById(id);


        candidate.setName(
                candidateDetails.getName()
        );

        candidate.setEmail(
                candidateDetails.getEmail()
        );

        candidate.setPhone(
                candidateDetails.getPhone()
        );

        candidate.setPosition(
                candidateDetails.getPosition()
        );

        candidate.setExperience(
                candidateDetails.getExperience()
        );

        candidate.setStatus(
                candidateDetails.getStatus()
        );


        return candidateRepository.save(candidate);
    }


    /* =====================================================
       DELETE
    ===================================================== */

    public void deleteCandidate(Long id) {

        Candidate candidate =
                getCandidateById(id);

        candidateRepository.delete(candidate);
    }


    /* =====================================================
       STATUS
    ===================================================== */

    public List<Candidate> getCandidatesByStatus(
            String status) {

        return candidateRepository.findByStatus(
                status
        );
    }
}