package com.user.repository;

import com.user.entity.Candidate;
import com.user.entity.Company;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CompanyRepository extends JpaRepository<Company, Long> {

  /*  @Query("SELECT c FROM Company c WHERE c.isActive = true")
    List<Company> findActiveCompany();*/


    Company findByUser_Id(Long id);
}