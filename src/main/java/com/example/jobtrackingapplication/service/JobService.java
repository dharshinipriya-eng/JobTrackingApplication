package com.example.jobtrackingapplication.service;

import com.example.jobtrackingapplication.entity.JobUser;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public interface JobService {
    ResponseEntity<JobUser> createApplication(JobUser jobUser);
    ResponseEntity<List<JobUser>> getAllUsers();
    ResponseEntity<Optional<JobUser>> getUsersById(String id);
    ResponseEntity<JobUser> updateUser(String id, JobUser jobUser);
    ResponseEntity<String> deleteUser(String id);
}
