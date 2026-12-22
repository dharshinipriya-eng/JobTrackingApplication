package com.example.jobtrackingapplication.controller;

import com.example.jobtrackingapplication.entity.JobUser;
import com.example.jobtrackingapplication.service.JobService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.RequestEntity;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;
@CrossOrigin(origins ={
                "http://localhost:3000",
                "http://localhost:5173"
})
@RestController
@RequestMapping("/jobDetail")
public class JobController {
    @Autowired
    JobService jobService;
    @PostMapping("/addUser")
    public ResponseEntity<JobUser> addApplication(@Valid @RequestBody JobUser jobUser){
        return jobService.createApplication(jobUser);
    }
    @GetMapping("/getUser")
    public ResponseEntity<List<JobUser>> getUsers(){
        return jobService.getAllUsers();
    }
    @GetMapping("/getUser/{id}")
    public ResponseEntity<Optional<JobUser>>getUsersId(@PathVariable String id){
        return jobService.getUsersById(id);
    }
    @PutMapping("/updating/{id}")
    public ResponseEntity<JobUser> updateuser( @PathVariable String id,@Valid @RequestBody JobUser jobUser){
        return jobService.updateUser(id,jobUser);
    }
    @DeleteMapping("/delete/{id}")

    public ResponseEntity<String> deleteUser(@PathVariable String id){
          return jobService.deleteUser(id);
    }
}
