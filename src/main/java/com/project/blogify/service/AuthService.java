package com.project.blogify.service;

import com.project.blogify.dto.AuthRequest;
import com.project.blogify.dto.AuthResponse;
import com.project.blogify.dto.RegisterRequest;
import org.springframework.web.bind.annotation.RequestBody;

public interface AuthService {
    AuthResponse login(AuthRequest request);
    void register(@RequestBody RegisterRequest request);
}
