package com.example.jobtrackingapplication.ServiceImpl;

import com.example.jobtrackingapplication.Security.JwtService;
import com.example.jobtrackingapplication.dto.AuthResponse;
import com.example.jobtrackingapplication.dto.LoginRequest;
import com.example.jobtrackingapplication.dto.RegisterRequest;
import com.example.jobtrackingapplication.entity.AppUser;
import com.example.jobtrackingapplication.repository.UserRepository;
import com.example.jobtrackingapplication.service.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.RequestBody;

import java.util.List;

@Service
public class AuthServiceImpl implements AuthService {
    @Autowired
    PasswordEncoder passwordEncoder;
    @Autowired
    UserRepository userRepository;
    @Autowired
    JwtService jwtService;
    @Override
    public AppUser register(RegisterRequest request) {
        if(userRepository.existsByEmail(request.getEmail())){
            throw new RuntimeException("user is already registered");
        }
        AppUser appuser=new AppUser();
        appuser.setName(request.getName());
        appuser.setPassword(passwordEncoder.encode(request.getPassword()));
        appuser.setEmail(request.getEmail());
        appuser.setRole("User");
        return userRepository.save(appuser);
    }
    @Override
    public AuthResponse login(LoginRequest loginRequest) {
        AppUser users=userRepository.findByEmail(loginRequest.getEmail()).orElseThrow(()->new RuntimeException("user is not registered"));
        if(!passwordEncoder.matches(loginRequest.getPassword(), users.getPassword())){
            throw new RuntimeException("password is not valid");
        }
        String token= jwtService.generateToken(users.getEmail());
        return new AuthResponse("login Successfull",token);

    }
    @Override
    public ResponseEntity<List<AppUser>> allUsers(){
         List<AppUser> users=userRepository.findAll();
         return ResponseEntity.ok(users);
    }
}
