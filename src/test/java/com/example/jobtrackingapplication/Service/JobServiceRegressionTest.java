package com.example.jobtrackingapplication.Service;
import com.example.jobtrackingapplication.ServiceImpl.ServiceImpl;
import com.example.jobtrackingapplication.entity.AppUser;
import com.example.jobtrackingapplication.entity.JobUser;
import com.example.jobtrackingapplication.repository.JobRepository;
import com.example.jobtrackingapplication.repository.UserRepository;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;

import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class JobServiceRegressionTest {
    @Mock
    private JobRepository jobRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private ServiceImpl jobService;

    private AppUser appUser;

    private final String userId = "user-101";
    private final String email = "user101@gmail.com";

    @BeforeEach
    void setUp() {

        appUser = mock(AppUser.class);

        when(appUser.getId()).thenReturn(userId);

        when(userRepository.findByEmail(email))
                .thenReturn(Optional.of(appUser));

        SecurityContextHolder.getContext().setAuthentication(
                new UsernamePasswordAuthenticationToken(
                        email, null
                )
        );
    }

    @AfterEach
    void cleanUp() {
        SecurityContextHolder.clearContext();
    }

    // TEST 1: Create job application

    @Test
    void testCreateApplication() {

        JobUser job = new JobUser();

        job.setCmpName("ABC Tech");
        job.setJobTitle("Developer");
        job.setLocation("Chennai");
        job.setStatus("Applied");

        when(jobRepository.save(any(JobUser.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<JobUser> response =
                jobService.createApplication(job);

        assertEquals(201, response.getStatusCode().value());
        assertNotNull(response.getBody());
        assertEquals("ABC Tech", response.getBody().getCmpName());
        assertEquals(userId, response.getBody().getUserId());

        verify(jobRepository).save(job);
    }

    // TEST 2: Get all jobs belonging to logged-in user

    @Test
    void testGetAllUsers() {

        JobUser job = new JobUser();

        job.setCmpName("ABC Tech");
        job.setUserId(userId);

        when(jobRepository.findByUserId(userId))
                .thenReturn(List.of(job));

        ResponseEntity<List<JobUser>> response =
                jobService.getAllUsers();

        assertEquals(200, response.getStatusCode().value());
        assertEquals(1, response.getBody().size());
        assertEquals("ABC Tech",
                response.getBody().get(0).getCmpName());

        verify(jobRepository).findByUserId(userId);
    }

    // TEST 3: Get job by ID belonging to logged-in user

    @Test
    void testGetUsersById() {

        JobUser job = new JobUser();

        job.setUserId(userId);
        job.setCmpName("ABC Tech");

        when(jobRepository.findById("job-101"))
                .thenReturn(Optional.of(job));

        ResponseEntity<Optional<JobUser>> response =
                jobService.getUsersById("job-101");

        assertEquals(200, response.getStatusCode().value());
        assertTrue(response.getBody().isPresent());
        assertEquals("ABC Tech",
                response.getBody().get().getCmpName());
    }

    // TEST 4: Prevent access to another user's job

    @Test
    void testGetJobByIdForAnotherUser() {

        JobUser job = new JobUser();

        job.setUserId("another-user");

        when(jobRepository.findById("job-102"))
                .thenReturn(Optional.of(job));

        ResponseEntity<Optional<JobUser>> response =
                jobService.getUsersById("job-102");

        assertEquals(404, response.getStatusCode().value());

        verify(jobRepository, never()).save(any());
    }

    // TEST 5: Update existing job

    @Test
    void testUpdateUser() {

        JobUser existingJob = new JobUser();

        existingJob.setUserId(userId);
        existingJob.setCmpName("Old Company");

        JobUser updatedJob = new JobUser();

        updatedJob.setCmpName("New Company");
        updatedJob.setJobTitle("Java Developer");
        updatedJob.setLocation("Coimbatore");
        updatedJob.setStatus("Interview");

        when(jobRepository.findById("job-101"))
                .thenReturn(Optional.of(existingJob));

        when(jobRepository.save(any(JobUser.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        ResponseEntity<JobUser> response =
                jobService.updateUser("job-101", updatedJob);

        assertEquals(200, response.getStatusCode().value());
        assertEquals("New Company",
                response.getBody().getCmpName());
        assertEquals("Java Developer",
                response.getBody().getJobTitle());

        verify(jobRepository).save(existingJob);
    }

    // TEST 6: Prevent updating another user's job

    @Test
    void testUpdateAnotherUsersJob() {

        JobUser existingJob = new JobUser();

        existingJob.setUserId("another-user");

        JobUser updatedJob = new JobUser();

        updatedJob.setCmpName("New Company");

        when(jobRepository.findById("job-102"))
                .thenReturn(Optional.of(existingJob));

        ResponseEntity<JobUser> response =
                jobService.updateUser("job-102", updatedJob);

        assertEquals(404, response.getStatusCode().value());

        verify(jobRepository, never()).save(any());
    }

    // TEST 7: Delete own job

    @Test
    void testDeleteUser() {

        JobUser job = new JobUser();

        job.setUserId(userId);

        when(jobRepository.findById("job-101"))
                .thenReturn(Optional.of(job));

        ResponseEntity<String> response =
                jobService.deleteUser("job-101");

        assertEquals(200, response.getStatusCode().value());
        assertEquals("user is deleted successfully",
                response.getBody());

        verify(jobRepository).deleteById("job-101");
    }

    // TEST 8: Prevent deleting another user's job

    @Test
    void testDeleteAnotherUsersJob() {

        JobUser job = new JobUser();

        job.setUserId("another-user");

        when(jobRepository.findById("job-102"))
                .thenReturn(Optional.of(job));

        ResponseEntity<String> response =
                jobService.deleteUser("job-102");

        assertEquals(404, response.getStatusCode().value());

        verify(jobRepository, never()).deleteById(anyString());
    }
}
