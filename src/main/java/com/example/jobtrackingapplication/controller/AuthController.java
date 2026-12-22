package com.example.jobtrackingapplication.controller;

import com.example.jobtrackingapplication.dto.AuthResponse;
import com.example.jobtrackingapplication.dto.LoginRequest;
import com.example.jobtrackingapplication.dto.MessageResponse;
import com.example.jobtrackingapplication.dto.RegisterRequest;
import com.example.jobtrackingapplication.entity.AppUser;
import com.example.jobtrackingapplication.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/auth")
@CrossOrigin(origins ={
        "http://localhost:3000",
        "http://localhost:5173"
        })
public class AuthController {
    @Autowired
    AuthService authService;
    @GetMapping("all")
    public ResponseEntity<List<AppUser>> getUser(){
        return authService.allUsers();
    }

    @PostMapping("/registering")
    public ResponseEntity<MessageResponse> messageRes(@RequestBody  RegisterRequest request) {
        System.out.println("Registration API called");
        authService.register(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(new MessageResponse("registration successfull"));
    }
    @PostMapping("/loginn")
    public ResponseEntity<AuthResponse> login(@RequestBody LoginRequest loginRequest){
        AuthResponse res=authService.login(loginRequest);
        return ResponseEntity.ok(res);
    }
}
