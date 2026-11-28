package com.user.dto;

import lombok.Data;

@Data
public class JwtResponse {

    private String token;
    private String username;
    private String role;


}
