package com.user.controller;

import com.user.entity.RecruitmentSettings;
import com.user.service.RecruitmentSettingsService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@AllArgsConstructor
@RequestMapping("/settings")
public class RecruitmentSettingsController {

    private final RecruitmentSettingsService settingsService;

    @PostMapping
    public ResponseEntity<RecruitmentSettings> saveSettings(@RequestBody RecruitmentSettings settings) {
        return ResponseEntity.status(HttpStatus.OK).body(settingsService.saveSettings(settings));
    }
    @GetMapping("/{id}")
    public ResponseEntity<RecruitmentSettings> getSettings(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(settingsService.getSettings(id));

    }

}