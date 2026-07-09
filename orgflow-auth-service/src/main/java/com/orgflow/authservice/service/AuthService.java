package com.orgflow.authservice.service;

import com.orgflow.authservice.dto.AuthRequest;
import com.orgflow.authservice.dto.AuthResponse;
import com.orgflow.authservice.dto.RegisterRequest;

public interface AuthService {
    AuthResponse login(AuthRequest request);
    String register(RegisterRequest request);
}
