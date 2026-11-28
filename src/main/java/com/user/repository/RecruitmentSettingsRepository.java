package com.user.repository;

import com.user.entity.RecruitmentSettings;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface RecruitmentSettingsRepository extends JpaRepository<RecruitmentSettings, Long> {

    RecruitmentSettings findByUserId(long userId);
}
