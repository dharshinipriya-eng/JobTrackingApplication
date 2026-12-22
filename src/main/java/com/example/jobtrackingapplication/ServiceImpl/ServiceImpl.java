package com.example.jobtrackingapplication.ServiceImpl;

import com.example.jobtrackingapplication.entity.AppUser;
import com.example.jobtrackingapplication.entity.JobUser;
import com.example.jobtrackingapplication.repository.JobRepository;
import com.example.jobtrackingapplication.repository.UserRepository;
import com.example.jobtrackingapplication.service.JobService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ServiceImpl implements JobService {
    @Autowired
    JobRepository jobRepository;
    @Autowired
    UserRepository userRepository;

    public AppUser getLoggedIn(){
        String email= SecurityContextHolder.getContext().getAuthentication().getName();
        return userRepository.findByEmail(email).orElseThrow(()->new RuntimeException("email is not found"));
    }
    @Override
    public ResponseEntity<JobUser> createApplication(JobUser jobUser) {
        AppUser appUser=getLoggedIn();
        jobUser.setUserId(appUser.getId());
        JobUser saved=jobRepository.save(jobUser);
        return new ResponseEntity<>(saved,HttpStatus.CREATED);
    }

    @Override
    public ResponseEntity<List<JobUser>> getAllUsers() {
        AppUser appUser=getLoggedIn();
          List<JobUser> users=jobRepository.findByUserId(appUser.getId());
          return ResponseEntity.ok(users);
    }

//    @Override
//    public ResponseEntity<JobUser> getUsersById(String id) {
//        AppUser appUser=getLoggedIn();
/// /        return jobRepository.findById(id)
/// /                .map(ResponseEntity::ok)
/// /                .orElse(ResponseEntity.notFound().build());
//        return jobRepository.findById(id)
//                .filter(job->job.getUserId().equals(appUser.getId()))
//                .map(ResponseEntity::ok)
//                .orElse(ResponseEntity.notFound().build());
//    }

//@Override
//    public ResponseEntity<List<JobUser>> getUsersById(String id) {
//    AppUser appUser = getLoggedIn();
//    List<JobUser> jobUser = jobRepository.findByUserId(appUser.getId());
//    return ResponseEntity.ok(jobUser);
//}
@Override
    public ResponseEntity<Optional<JobUser>> getUsersById(String id) {
    AppUser appUser = getLoggedIn();
    Optional<JobUser> job=jobRepository.findById(id);
    if(job.isPresent()&&job.get().getUserId().equals(appUser.getId())){
        return ResponseEntity.ok(job);
    }
    return ResponseEntity.notFound().build();
}
    @Override
    public ResponseEntity<JobUser> updateUser(String id, JobUser jobUser) {
        AppUser appUser=getLoggedIn();
        Optional<JobUser> jUser=jobRepository.findById(id);
        if(jUser.isPresent()&&jUser.get().getUserId().equals(appUser.getId())) {
            JobUser jobUser1 = jUser.get();
            jobUser1.setCmpName(jobUser.getCmpName());
            jobUser1.setJobTitle(jobUser.getJobTitle());
            jobUser1.setLocation(jobUser.getLocation());
            jobUser1.setSalary(jobUser.getSalary());
            jobUser1.setStatus(jobUser.getStatus());
            JobUser updated = jobRepository.save(jobUser1);
            return ResponseEntity.ok(updated);
        }
        return ResponseEntity.notFound().build();
    }
//    @Override
//    public ResponseEntity<JobUser> updateUser(String id, JobUser jobUser) {
//        AppUser appUser=getLoggedIn();
//        JobUser jUser=jobRepository.findById(id)
//                        .filter(job->job.getUserId().equals(appUser.getId()))
//                                .orElse(null);
//        if(jUser==null){
//            return ResponseEntity.notFound().build();
//        }
//        jUser.setCmpName(jobUser.getCmpName());
//        jUser.setJobTitle(jobUser.getJobTitle());
//        jUser.setLocation(jobUser.getLocation());
//        jUser.setSalary(jobUser.getSalary());
//        jUser.setStatus(jobUser.getStatus());
//        JobUser updated=jobRepository.save(jUser);
//        return ResponseEntity.ok(updated);
//            }
@Override
public ResponseEntity<String> deleteUser(String id) {
    AppUser appUser=getLoggedIn();
    Optional<JobUser> jUser=jobRepository.findById(id);
    if(jUser.isPresent()&&jUser.get().getUserId().equals(appUser.getId())) {
      jobRepository.deleteById(id);
        return ResponseEntity.ok("user is deleted successfully");
    }
    return ResponseEntity.notFound().build();

}

//    @Override
//    public ResponseEntity<String> deleteUser(String id) {
//        AppUser appUser=getLoggedIn();
//        JobUser jUser=jobRepository.findById(id)
//                .filter(job->job.getUserId().equals(appUser.getId()))
//                .orElse(null);
//        if(jUser==null){
//            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("User Id is not found");
//        }
//        jobRepository.delete(jUser);
//        return ResponseEntity.ok("user is deleted successfully");
//
//    }
}
