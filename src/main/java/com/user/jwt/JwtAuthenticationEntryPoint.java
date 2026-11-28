package com.user.jwt;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.user.enums.Message;
import com.user.exception.ApiResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import java.io.IOException;

@Component
public class JwtAuthenticationEntryPoint implements AuthenticationEntryPoint {

    @Autowired
    private ObjectMapper objectMapper;


    @Override
    public void commence(HttpServletRequest request, HttpServletResponse response, AuthenticationException authException) throws IOException {
        response.setContentType("application/json");
        ApiResponse api = new ApiResponse();
        api.setSuccess(false);
        api.setMsg(Message.Token_is_Required.name());
        api.setHttpStatus(HttpStatus.UNAUTHORIZED);
        objectMapper.writeValue(response.getWriter(), api);
    }
}