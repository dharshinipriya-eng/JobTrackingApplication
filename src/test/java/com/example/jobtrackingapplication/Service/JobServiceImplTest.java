package com.example.jobtrackingapplication.Service;

import com.example.jobtrackingapplication.ServiceImpl.ServiceImpl;
import com.example.jobtrackingapplication.entity.AppUser;
import com.example.jobtrackingapplication.entity.JobUser;
import com.example.jobtrackingapplication.repository.JobRepository;
import com.example.jobtrackingapplication.repository.UserRepository;
import com.example.jobtrackingapplication.service.JobService;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.*;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;
import static org.mockito.Mockito.*;
@ExtendWith(MockitoExtension.class)
public class JobServiceImplTest {
    @Mock
    JobRepository jobRepository;
    @Mock
    UserRepository userRepository;

    @InjectMocks
    ServiceImpl jobService;

    @Test
    void testGetAll() {
        AppUser users = new AppUser();
        users.setId("user121");
        users.setEmail("user123@gmail.com");
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("user123@gmail.com", null, Collections.emptyList())
        );
        when(userRepository.findByEmail("user123@gmail.com"))
                .thenReturn(Optional.of(users));
        when(jobRepository.findByUserId("user121"))
                .thenReturn(Collections.emptyList());
        ResponseEntity<List<JobUser>> response = jobService.getAllUsers();
        assertNotNull(response.getBody());
        assertTrue(response.getBody().isEmpty());
        assertEquals(200, response.getStatusCode().value());
        verify(jobRepository).findByUserId("user121");
        SecurityContextHolder.clearContext();
    }

    @Test
    void testTwoApplication() {
        //JobUser jobUser=new JobUser();
        JobUser job1 = new JobUser();
        job1.setId("job101");
        job1.setCmpName("TCS");
        job1.setJobTitle("Java Developer");
        job1.setLocation("Chennai");
        job1.setStatus("Applied");
        job1.setSalary(30000);
        job1.setUserId("user121");

        JobUser job2 = new JobUser();
        job2.setId("job102");
        job2.setCmpName("Infosys");
        job2.setJobTitle("Software Engineer");
        job2.setLocation("Coimbatore");
        job2.setStatus("Selected");
        job2.setSalary(40000);
        job2.setUserId("user121");
        List<JobUser> listUser = List.of(job1, job2);
        AppUser users = new AppUser();
        users.setId("user123");
        users.setEmail("user123@gmail.com");
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("user123@gmail.com", null, Collections.emptyList())
        );
        when(jobRepository.findByUserId("user123"))
                .thenReturn(listUser);
        when(userRepository.findByEmail("user123@gmail.com"))
                .thenReturn(Optional.of(users));
        ResponseEntity<List<JobUser>> response = jobService.getAllUsers();
        assertEquals(2, response.getBody().size());
        assertEquals("TCS", response.getBody().get(0).getCmpName());
        assertEquals("Infosys", response.getBody().get(1).getCmpName());
        verify(jobRepository, times(1)).findByUserId("user123");
        SecurityContextHolder.clearContext();
    }

    @Test
    void getUsersById() {
        AppUser users = new AppUser();
        users.setId("user124");
        users.setEmail("user124gmail.com");
        JobUser job1 = new JobUser();
        job1.setId("job101");
        job1.setCmpName("TCS");
        job1.setJobTitle("Java Developer");
        job1.setLocation("Chennai");
        job1.setStatus("Applied");
        job1.setSalary(30000);
        job1.setUserId("user121");
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("user124@gmail.com", null, Collections.emptyList())
        );
        when(jobRepository.findById("job101"))
                .thenReturn(Optional.of(job1));
        when(userRepository.findByEmail("user124@gmail.com"))
                .thenReturn(Optional.of(users));
        ResponseEntity<Optional<JobUser>> response =
                jobService.getUsersById("job101");
        assertEquals(404, response.getStatusCode().value());
        assertNull(response.getBody());
        verify(jobRepository).findById("job101");
        SecurityContextHolder.clearContext();
    }

    @Test
    void getUsersByIdSuccess() {
        AppUser user = new AppUser();
        user.setId("user124");
        user.setEmail("user124@gmail.com");
        JobUser job = new JobUser();
        job.setId("job101");
        job.setCmpName("TCS");
        job.setJobTitle("Java Developer");
        job.setLocation("Chennai");
        job.setStatus("Applied");
        job.setSalary(30000);
        job.setUserId("user124");
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        "user124@gmail.com", null, Collections.emptyList()
                )
        );
        when(userRepository.findByEmail("user124@gmail.com"))
                .thenReturn(Optional.of(user));
        when(jobRepository.findById("job101"))
                .thenReturn(Optional.of(job));
        ResponseEntity<Optional<JobUser>> response =
                jobService.getUsersById("job101");
        assertEquals(200, response.getStatusCode().value());
        assertTrue(response.getBody().isPresent());
        assertEquals("TCS", response.getBody().get().getCmpName());
        verify(jobRepository).findById("job101");
        SecurityContextHolder.clearContext();
    }

    @Test
    void UpdateUser() {
        AppUser user = new AppUser();
        user.setId("user124");
        user.setEmail("user124@gmail.com");
        JobUser job = new JobUser();
        job.setId("job101");
        job.setCmpName("TCS");
        job.setJobTitle("Java Developer");
        job.setLocation("Chennai");
        job.setStatus("Applied");
        job.setSalary(30000);
        job.setUserId("user124");

        JobUser update = new JobUser();
        update.setCmpName("Infosys");
        update.setJobTitle("Software Developer");
        update.setLocation("Bangalore");
        update.setStatus("Selected");
        update.setSalary(60000);
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        "user124@gmail.com", null, Collections.emptyList()
                )
        );
        when(jobRepository.findById("job101"))
                .thenReturn(Optional.of(job));
        when(userRepository.findByEmail("user124@gmail.com"))
                .thenReturn(Optional.of(user));
        when(jobRepository.save(any(JobUser.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));
        ResponseEntity<JobUser> response = jobService.updateUser("job101", update);
        assertEquals(200, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertEquals("Infosys", response.getBody().getCmpName());
        assertEquals("Software Developer", response.getBody().getJobTitle());
        verify(jobRepository).save(any(JobUser.class));
        SecurityContextHolder.clearContext();
    }
    @Test
    void UpdateUserFailure() {
        AppUser user = new AppUser();
        user.setId("user124");
        user.setEmail("user124@gmail.com");
        JobUser job = new JobUser();
        job.setId("job101");
        job.setCmpName("TCS");
        job.setJobTitle("Java Developer");
        job.setLocation("Chennai");
        job.setStatus("Applied");
        job.setSalary(30000);
        job.setUserId("user122");

        JobUser update = new JobUser();
        update.setCmpName("Infosys");
        update.setJobTitle("Software Developer");
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        "user124@gmail.com", null, Collections.emptyList()
                )
        );
        when(jobRepository.findById("job101"))
                .thenReturn(Optional.of(job));
        when(userRepository.findByEmail("user124@gmail.com"))
                .thenReturn(Optional.of(user));

        ResponseEntity<JobUser> response = jobService.updateUser("job101", update);
        assertEquals(404, response.getStatusCode().value());
        assertNull(response.getBody());

        verify(jobRepository,never()).save(any(JobUser.class));
        SecurityContextHolder.clearContext();
    }
    @Test
    void deleteUser(){
        AppUser users=new AppUser();
        users.setEmail("user125@gmail.com");
        users.setId("user125");
        JobUser job=new JobUser();
        job.setId("job101");
        job.setCmpName("TCS");
        job.setJobTitle("Java Developer");
        job.setLocation("Chennai");
        job.setStatus("Applied");
        job.setSalary(30000);
        job.setUserId("user125");
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("user125@gmail.com",null,Collections.emptyList())
        );
        when(jobRepository.findById("job101"))
                .thenReturn(Optional.of(job));
        when(userRepository.findByEmail("user125@gmail.com"))
                .thenReturn(Optional.of(users));
        ResponseEntity<String> response=jobService.deleteUser("job101");
        assertEquals(200,response.getStatusCode().value());
        assertNotNull(response.getBody());
        verify(jobRepository,times(1)).deleteById("job101");
        SecurityContextHolder.clearContext();
    }
    @Test
    void deleteUserFailure(){
        AppUser users=new AppUser();
        users.setEmail("user125@gmail.com");
        users.setId("user125");
        JobUser job=new JobUser();
        job.setId("job101");
        job.setCmpName("TCS");
        job.setJobTitle("Java Developer");
        job.setLocation("Chennai");
        job.setStatus("Applied");
        job.setSalary(30000);
        job.setUserId("user123");
        SecurityContextHolder.getContext().setAuthentication(
               new  UsernamePasswordAuthenticationToken("user125@gmail.com",null,Collections.emptyList())
        );
         when(jobRepository.findById("job101"))
                 .thenReturn(Optional.of(job));
         when(userRepository.findByEmail("user125@gmail.com"))
                 .thenReturn(Optional.of(users));
         ResponseEntity<String> response=jobService.deleteUser("job101");
         assertEquals(404,response.getStatusCode().value());
         assertNull(response.getBody());
         verify(jobRepository,never()).deleteById("job101");
         SecurityContextHolder.clearContext();
    }
    @Test
    void createApplicationSuccess(){
        AppUser users=new AppUser();
        users.setEmail("user125@gmail.com");
        users.setId("user125");
        JobUser job=new JobUser();
        job.setId("job101");
        job.setCmpName("TCS");
        job.setJobTitle("Java Developer");
        job.setLocation("Chennai");
        job.setStatus("Applied");
        job.setSalary(30000);
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("user125@gmail.com",null,Collections.emptyList())
        );
        when(userRepository.findByEmail("user125@gmail.com"))
                .thenReturn(Optional.of(users));
        when(jobRepository.save(any(JobUser.class)))
                .thenAnswer(invocation->invocation.getArgument(0));
        ResponseEntity<JobUser> response=jobService.createApplication(job);
        assertEquals(201,response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertEquals("TCS",response.getBody().getCmpName());
        assertEquals("user125",response.getBody().getUserId());
        verify(jobRepository,times(1)).save(any(JobUser.class));
        SecurityContextHolder.clearContext();
    }
    @Test
    void createApplicationWrongId(){
        AppUser users=new AppUser();
        users.setEmail("user125@gmail.com");
        users.setId("user125");
        JobUser job=new JobUser();
        job.setId("job101");
        job.setCmpName("TCS");
        job.setJobTitle("Java Developer");
        job.setLocation("Chennai");
        job.setStatus("Applied");
        job.setSalary(30000);
        job.setUserId("user999");
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("user125@gmail.com",null,Collections.emptyList())
        );
        when(userRepository.findByEmail("user125@gmail.com"))
                .thenReturn(Optional.of(users));
        when(jobRepository.save(any(JobUser.class)))
                .thenAnswer(invocation->invocation.getArgument(0));
        ResponseEntity<JobUser> response=jobService.createApplication(job);
        assertEquals(201,response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertEquals("user125",response.getBody().getUserId());
        assertNotEquals("user999",response.getBody().getUserId());
        verify(jobRepository,times(1)).save(any(JobUser.class));
        SecurityContextHolder.clearContext();
    }
    @Test
    void createApplicationUser_Not_Found() {
        JobUser job = new JobUser();
        job.setCmpName("TCS");
        job.setJobTitle("Java Developer");
        job.setLocation("Chennai");
        job.setStatus("Applied");
        job.setSalary(30000);
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("unknown@gmail.com", null, Collections.emptyList())
        );
        when(userRepository.findByEmail("unknown@gmail.com"))
                .thenReturn(Optional.empty());
        RuntimeException exception = assertThrows(
                RuntimeException.class, () -> jobService.createApplication(job)
        );
        assertEquals("email is not found", exception.getMessage());
        verify(jobRepository, never()).save(any(JobUser.class));
        SecurityContextHolder.clearContext();
    }
    @Test
    void application_not_found(){
        AppUser users=new AppUser();
        users.setId("user121");
        users.setEmail("user121@gmail.com");
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("user121@gmail.com",null,Collections.emptyList())
        );
        when(userRepository.findByEmail("user121@gmail.com"))
                .thenReturn(Optional.of(users));
        when(jobRepository.findById("job991"))
                .thenReturn(Optional.empty());
        ResponseEntity<Optional<JobUser>> response=jobService.getUsersById("job991");
        assertEquals(404,response.getStatusCode().value());
        assertNull(response.getBody());
        verify(jobRepository,times(1)).findById("job991");
        SecurityContextHolder.clearContext();
    }
    @Test
    void updateApplication_not_Found(){
        AppUser users=new AppUser();
        users.setId("user127");
        users.setEmail("user127@gmail.com");
        JobUser job = new JobUser();
        job.setCmpName("TCS");
        job.setJobTitle("Java Developer");
        job.setLocation("Chennai");
        job.setStatus("Applied");
        job.setSalary(30000);
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("user127@gmail.com",null,Collections.emptyList())
        );
        when(userRepository.findByEmail("user127@gmail.com"))
                .thenReturn(Optional.of(users));
        when(jobRepository.findById("job991"))
                .thenReturn(Optional.empty());
        ResponseEntity<JobUser> response=jobService.updateUser("job991",job);
        assertEquals(404,response.getStatusCode().value());
        assertNull(response.getBody());
        verify(jobRepository,never()).save(any(JobUser.class));
        SecurityContextHolder.clearContext();
    }
    @Test
    void deleteApplication_not_Found(){
        AppUser users=new AppUser();
        users.setId("user127");
        users.setEmail("user127@gmail.com");
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("user127@gmail.com",null,Collections.emptyList())
        );
        when(userRepository.findByEmail("user127@gmail.com"))
                .thenReturn(Optional.of(users));
        when(jobRepository.findById("job991"))
                .thenReturn(Optional.empty());
        ResponseEntity<String> response=jobService.deleteUser("job991");
        assertEquals(404,response.getStatusCode().value());
        assertNull(response.getBody());
        verify(jobRepository,never()).deleteById("job991");
        SecurityContextHolder.clearContext();
    }
    @Test
    void deleteApplication_another_User(){
        AppUser users=new AppUser();
        users.setId("user127");
        users.setEmail("user127@gmail.com");
        JobUser job = new JobUser();
        job.setCmpName("TCS");
        job.setJobTitle("Java Developer");
        job.setLocation("Chennai");
        job.setStatus("Applied");
        job.setSalary(30000);
        job.setUserId("user128");
        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken("user127@gmail.com",null,Collections.emptyList())
        );
        when(userRepository.findByEmail("user127@gmail.com"))
                .thenReturn(Optional.of(users));
        when(jobRepository.findById("user128"))
                .thenReturn(Optional.empty());
        ResponseEntity<String> response=jobService.deleteUser("user128");
        assertEquals(404,response.getStatusCode().value());
        assertNull(response.getBody());
        verify(jobRepository,never()).deleteById("user128");
        SecurityContextHolder.clearContext();
    }
    @Test
    void authorizationTest(){
        AppUser users=new AppUser();
        users.setId("user1");
       JobUser job=new JobUser();
       job.setId("130");
       job.setUserId("user2");
       SecurityContextHolder.getContext().setAuthentication(
              new UsernamePasswordAuthenticationToken("test@gmail.com",null,Collections.emptyList())
       );
       when(userRepository.findByEmail("test@gmail.com"))
               .thenReturn(Optional.of(users));
       when(jobRepository.findById("130"))
               .thenReturn(Optional.of(job));
       ResponseEntity<Optional<JobUser>>  response=jobService.getUsersById("130");
       assertEquals(HttpStatus.NOT_FOUND,response.getStatusCode());
        assertNull(response.getBody());
       verify(jobRepository,times(1)).findById("130");
    }
    @Test
    void updateAnotherUsersApplicationTest() {

        AppUser appUser = new AppUser();
        appUser.setId("user1");

        JobUser existingJob = new JobUser();
        existingJob.setId("130");
        existingJob.setUserId("user2");

        JobUser updatedJob = new JobUser();
        updatedJob.setCmpName("ABC Tech");
        updatedJob.setJobTitle("Java Developer");
        updatedJob.setLocation("Chennai");
        updatedJob.setStatus("Selected");
        updatedJob.setSalary(40000);

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        "test@gmail.com",
                        null,
                        Collections.emptyList()
                )
        );

        when(userRepository.findByEmail("test@gmail.com"))
                .thenReturn(Optional.of(appUser));

        when(jobRepository.findById("130"))
                .thenReturn(Optional.of(existingJob));

        ResponseEntity<JobUser> response =
                jobService.updateUser("130", updatedJob);

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertNull(response.getBody());

        verify(jobRepository, times(1)).findById("130");
        verify(jobRepository, never()).save(any(JobUser.class));
    }
    }
