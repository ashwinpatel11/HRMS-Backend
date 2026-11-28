package com.user.repository;

import com.user.entity.PersonalDetail;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PersonalDetailRepository extends JpaRepository<PersonalDetail, Long> {


    PersonalDetail findByUser_Id(Long id);
}
