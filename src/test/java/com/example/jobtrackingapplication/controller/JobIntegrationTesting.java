//package com.example.jobtrackingapplication.controller;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.resttestclient.TestRestTemplate;
//import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureRestTestClient;
//import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.web.server.LocalServerPort;
//import org.springframework.test.context.ActiveProfiles;
//import org.springframework.test.web.servlet.client.RestTestClient;
//
//public class JobIntegrationTesting {
//
//package com.example.jobtrackingapplication;
//
//import com.example.jobtrackingapplication.entity.AppUser;
//import com.example.jobtrackingapplication.entity.JobUser;
//import com.example.jobtrackingapplication.repository.JobRepository;
//import com.example.jobtrackingapplication.repository.UserRepository;
//
//import org.junit.jupiter.api.BeforeEach;
//import org.junit.jupiter.api.Test;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.context.SpringBootTest;
//import org.springframework.boot.test.web.client.TestRestTemplate;
//import org.springframework.boot.test.web.server.LocalServerPort;
//import org.springframework.boot.resttestclient.autoconfigure.AutoConfigureTestRestTemplate;
//import org.springframework.http.HttpEntity;
//import org.springframework.http.HttpHeaders;
//import org.springframework.http.HttpMethod;
//import org.springframework.http.MediaType;
//import org.springframework.http.ResponseEntity;
//import org.springframework.test.context.ActiveProfiles;
//
//import java.util.Map;
//
//import static org.junit.jupiter.api.Assertions.*;
//
//    @SpringBootTest(
//            webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
//    )
//    @AutoConfigureTestRestTemplate
//    @ActiveProfiles("test")
//    class JobTrackingIntegrationTest {
//
//        @LocalServerPort
//        private int port;
//
//        @Autowired
//        private TestRestTemplate restTemplate;
//
//        @Autowired
//        private JobRepository jobRepository;
//
//        @Autowired
//        private UserRepository userRepository;
//
//        private String baseUrl;
//
//        @BeforeEach
//        void cleanDatabase() {
//            jobRepository.deleteAll();
//            userRepository.deleteAll();
//
//            baseUrl = "http://localhost:" + port;
//        }
//
//        @Test
//        void testCompleteJobApplicationFlow() {
//
//            // STEP 1: Register user
//
//            Map<String, String> registerData = Map.of(
//                    "name", "Test User",
//                    "email", "user101@gmail.com",
//                    "password", "user101@123"
//            );
//
//            ResponseEntity<String> registerResponse =
//                    restTemplate.postForEntity(
//                            baseUrl + "/auth/registering",
//                            registerData,
//                            String.class
//                    );
//
//            assertTrue(
//                    registerResponse.getStatusCode().is2xxSuccessful()
//            );
//
//
//            // STEP 2: Login and obtain JWT token
//
//            Map<String, String> loginData = Map.of(
//                    "email", "user101@gmail.com",
//                    "password", "user101@123"
//            );
//
//            ResponseEntity<Map> loginResponse =
//                    restTemplate.postForEntity(
//                            baseUrl + "/auth/loginn",
//                            loginData,
//                            Map.class
//                    );
//
//            assertTrue(
//                    loginResponse.getStatusCode().is2xxSuccessful()
//            );
//
//            String token = (String) loginResponse.getBody().get("token");
//
//            assertNotNull(token);
//
//
//            // STEP 3: Create Authorization header
//
//            HttpHeaders headers = new HttpHeaders();
//
//            headers.setContentType(MediaType.APPLICATION_JSON);
//
//            headers.setBearerAuth(token);
//
//
//            // STEP 4: Add job application
//
//            Map<String, Object> jobData = Map.of(
//                    "cmpName", "ABC Tech",
//                    "jobTitle", "Developer",
//                    "location", "Chennai",
//                    "status", "Applied",
//                    "salary", 30000
//            );
//
//            HttpEntity<Map<String, Object>> jobRequest =
//                    new HttpEntity<>(jobData, headers);
//
//            ResponseEntity<String> addJobResponse =
//                    restTemplate.exchange(
//                            baseUrl + "/jobDetail/addUser",
//                            HttpMethod.POST,
//                            jobRequest,
//                            String.class
//                    );
//
//            assertTrue(
//                    addJobResponse.getStatusCode().is2xxSuccessful()
//            );
//
//
//            // STEP 5: Verify job is saved in MongoDB
//
//            assertEquals(1, jobRepository.count());
//
//            JobUser savedJob = jobRepository.findAll().get(0);
//
//            assertEquals("ABC Tech", savedJob.getCmpName());
//
//            assertEquals("Developer", savedJob.getJobTitle());
//
//            assertEquals("Chennai", savedJob.getLocation());
//
//
//            // STEP 6: Retrieve jobs using GET API
//
//            HttpEntity<Void> getRequest =
//                    new HttpEntity<>(headers);
//
//            ResponseEntity<String> getResponse =
//                    restTemplate.exchange(
//                            baseUrl + "/jobDetail/getUser",
//                            HttpMethod.GET,
//                            getRequest,
//                            String.class
//                    );
//
//            assertTrue(
//                    getResponse.getStatusCode().is2xxSuccessful()
//            );
//
//            assertNotNull(getResponse.getBody());
//        }
//    }
//
//}
