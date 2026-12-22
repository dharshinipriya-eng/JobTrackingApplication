package com.example.jobtrackingapplication.service;

import com.example.jobtrackingapplication.dto.AuthResponse;
import com.example.jobtrackingapplication.dto.LoginRequest;
import com.example.jobtrackingapplication.dto.RegisterRequest;
import com.example.jobtrackingapplication.entity.AppUser;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public interface AuthService {
    AppUser register(RegisterRequest request);
    AuthResponse  login(LoginRequest loginRequest);
    ResponseEntity<List<AppUser>> allUsers();

}
