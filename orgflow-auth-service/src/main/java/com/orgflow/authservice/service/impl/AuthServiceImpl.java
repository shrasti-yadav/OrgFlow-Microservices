package com.orgflow.authservice.service.impl;

import com.orgflow.authservice.dto.AuthRequest;
import com.orgflow.authservice.dto.AuthResponse;
import com.orgflow.authservice.dto.RegisterRequest;
import com.orgflow.authservice.model.User;
import com.orgflow.authservice.repository.UserRepository;
import com.orgflow.authservice.security.JwtUtils;
import com.orgflow.authservice.service.AuthService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private final UserRepository userRepository;
    private final JwtUtils jwtUtils;
    private final PasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Override
    public AuthResponse login(AuthRequest request) {
        User user = userRepository.findByUsername(request.getUsername())
                .orElseThrow(() -> new RuntimeException("Invalid Username or Password"));

        if (!passwordEncoder.matches(request.getPassword(), user.getPassword())) {
            throw new RuntimeException("Invalid Username or Password");
        }

        String jwt = jwtUtils.generateToken(user.getUsername(), user.getRole());
        return AuthResponse.builder()
                .jwt(jwt)
                .username(user.getUsername())
                .role(user.getRole())
                .build();
    }

    @Override
    public String register(RegisterRequest request) {
        if (userRepository.findByUsername(request.getUsername()).isPresent()) {
            throw new RuntimeException("Username already exists");
        }

        User user = User.builder()
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .role(request.getRole())
                .fullName(request.getFullName())
                .email(request.getEmail())
                .build();

        userRepository.save(user);
        return "User registered successfully!";
    }
}
