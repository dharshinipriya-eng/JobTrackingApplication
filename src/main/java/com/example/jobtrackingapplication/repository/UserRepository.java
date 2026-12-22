package com.example.jobtrackingapplication.repository;

import com.example.jobtrackingapplication.entity.AppUser;
import com.example.jobtrackingapplication.entity.JobUser;
import org.springframework.data.mongodb.repository.MongoRepository;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends MongoRepository<AppUser,String> {
    Optional<AppUser> findByEmail(String email);

    boolean existsByEmail(String email);


}
