package com.example.jobtrackingapplication.repository;

import com.example.jobtrackingapplication.entity.AppUser;
import com.example.jobtrackingapplication.entity.JobUser;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;

public interface JobRepository extends MongoRepository<JobUser,String> {
    List<JobUser> findByUserId(String userId);
}
