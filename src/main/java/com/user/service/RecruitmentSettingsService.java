package com.user.service;

import com.user.entity.RecruitmentSettings;
import com.user.entity.User;
import com.user.repository.RecruitmentSettingsRepository;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class RecruitmentSettingsService {

    private final RecruitmentSettingsRepository settingsRepository;

    public RecruitmentSettings getSettings(long id) {
        return settingsRepository.findByUserId(id);
    }

    public RecruitmentSettings saveSettings(RecruitmentSettings newSettings) {
        RecruitmentSettings settings = null;
        if (newSettings.getUserId() == 0) {
            settings = new RecruitmentSettings();
        } else {
            settings = settingsRepository.findByUserId(newSettings.getUserId());
        }
        settings.setEmailNotification(newSettings.isEmailNotification());
        settings.setInterviewReminder(newSettings.isInterviewReminder());
        settings.setCandidateNotification(newSettings.isCandidateNotification());
        settings.setAutoReject(newSettings.isAutoReject());
        settings.setDefaultJobType(newSettings.getDefaultJobType());
        settings.setDefaultLocation(newSettings.getDefaultLocation());
        settings.setDefaultExperience(newSettings.getDefaultExperience());
        return settingsRepository.save(settings);
    }

    private RecruitmentSettings createDefaultSettings() {
        RecruitmentSettings settings = new RecruitmentSettings();
        settings.setEmailNotification(true);
        settings.setInterviewReminder(true);
        settings.setCandidateNotification(true);
        settings.setAutoReject(false);
        settings.setDefaultJobType("Full Time");
        settings.setDefaultLocation("Mumbai");
        settings.setDefaultExperience("3-5 Years");
        return settingsRepository.save(settings);
    }
}