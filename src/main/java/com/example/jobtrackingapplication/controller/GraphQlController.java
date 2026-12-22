package com.example.jobtrackingapplication.controller;
import com.example.jobtrackingapplication.entity.JobUser;
import com.example.jobtrackingapplication.repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.graphql.data.method.annotation.Argument;
import org.springframework.graphql.data.method.annotation.Arguments;
import org.springframework.graphql.data.method.annotation.MutationMapping;
import org.springframework.graphql.data.method.annotation.QueryMapping;
import org.springframework.stereotype.Controller;
import java.util.List;
import java.util.Map;
@Controller
public class GraphQlController {
    @Autowired
    JobRepository jobRepository;
    @QueryMapping
    public List<JobUser> getAllJobs(){
        return jobRepository.findAll();
    }
    @QueryMapping
    public JobUser getJobsById(@Argument String id){
        return jobRepository.findById(id).orElse(null);
    }
    @MutationMapping
    public JobUser addUser(@Argument String cmpName,@Argument String jobTitle,@Argument String location){
          JobUser job=new JobUser();
          job.setCmpName(cmpName);
          job.setJobTitle(jobTitle);
          job.setLocation(location);
          return jobRepository.save(job);
    }
    @MutationMapping
    public JobUser updateUser(@Argument String id, @Argument Map<String,Object> input){
      JobUser jobs=jobRepository.findById(id).orElseThrow(()->new RuntimeException("id is not exists"));
        jobs.setCmpName((String) input.get("cmpName"));
        jobs.setJobTitle((String) input.get("jobTitle"));
        jobs.setLocation((String) input.get("location"));
        jobs.setStatus((String) input.get("status"));
        Object salary=input.get("salary");
        if(salary!=null){
            jobs.setSalary(((Number) salary).doubleValue());
        }
        return jobRepository.save(jobs);
    }
    @MutationMapping
    public boolean deleteUser(@Argument String id){
        JobUser jobs=jobRepository.findById(id).orElseThrow(()->new RuntimeException("Id is not found"));
        jobRepository.delete(jobs);
        return true;
    }
}