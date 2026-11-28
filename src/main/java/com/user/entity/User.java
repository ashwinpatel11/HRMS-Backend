package com.user.entity;

import com.user.dto.UserRequestDto;
import jakarta.persistence.Entity;
import lombok.Data;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

@Data
@Entity
public class User extends BaseEntity implements UserDetails, Serializable {

    private String name;
    private String email;
    private String mobile;
    private String password;
    private String role;
    private boolean isActive;
    private long leaveBalance;
    private LocalDate joiningDate;
    private long companyId;


    @Override
    public Collection<? extends GrantedAuthority> getAuthorities() {
        return List.of();
    }


    @Override
    public String getUsername() {
        return email;
    }

    @Override
    public boolean isAccountNonExpired() {
        return true;
    }

    @Override
    public boolean isAccountNonLocked() {
        return true;
    }

    @Override
    public boolean isCredentialsNonExpired() {
        return true;
    }

    @Override
    public boolean isEnabled() {
        return true;
    }

    public static User dtoToUser(UserRequestDto userRequestDto) {
        User user = new User();
        user.setName(userRequestDto.name());
        user.setMobile(userRequestDto.mobile());
        user.setPassword(userRequestDto.password());
        user.setEmail(userRequestDto.email());
        return user;

    }


}
