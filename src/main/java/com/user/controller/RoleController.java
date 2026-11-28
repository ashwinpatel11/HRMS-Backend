package com.user.controller;

import com.user.dto.RoleDto;
import com.user.entity.Role;
import com.user.enums.UserRole;
import com.user.service.RoleService;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/role")
@AllArgsConstructor
public class RoleController {

    private final RoleService roleService;

    @PostMapping
    public ResponseEntity<String> addRole(@RequestParam String description, @RequestParam String grade, @RequestParam UserRole userRole) {
        return ResponseEntity.status(HttpStatus.CREATED).body(roleService.addRole(description, grade, userRole));
    }

    @GetMapping("/{id}")
    public ResponseEntity<RoleDto> getRole(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.CREATED).body(roleService.getRole(id));
    }

    @GetMapping
    public ResponseEntity<List<RoleDto>> getAllRoles() {
        return ResponseEntity.ok(roleService.getAllRoles());
    }

}
