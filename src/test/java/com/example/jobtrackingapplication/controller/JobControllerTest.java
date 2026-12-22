package com.example.jobtrackingapplication.controller;

import com.example.jobtrackingapplication.Security.JwtService;
import com.example.jobtrackingapplication.entity.JobUser;
import com.example.jobtrackingapplication.service.JobService;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.context.annotation.Import;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(JobController.class)
 @AutoConfigureMockMvc(addFilters = false)
@Import(GlobalExceptionHandler.class)
public class JobControllerTest {
    @Autowired
    private MockMvc mockMvc;
    @MockitoBean
    private JobService jobService;
    @MockitoBean
    private JwtService jwtService;

    @Test
    void testCompanyName() throws Exception {
        String json = """
                {
                "cmpName":"",
                 "jobTitle":"Java Developer",
                 "location":"Chennai",
                  "status":"Applied",
                  "salary":30000
                }
                """;
        mockMvc.perform(post("/jobDetail/addUser")
                        .contentType("application/json")
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.cmpName").exists());
        verify(jobService, never()).createApplication(any(JobUser.class));
    }

    @Test
    void testJobTitle() throws Exception {
        String json = """
                {
                "cmpName":"ABC",
                 "jobTitle":"",
                 "location":"Chennai",
                  "status":"Applied",
                  "salary":30000
                }
                """;
        mockMvc.perform(post("/jobDetail/addUser")
                        .contentType("application/json")
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.jobTitle").exists());
        verify(jobService, never()).createApplication(any(JobUser.class));
    }

    @Test
    void testLocation() throws Exception {
        String json = """
                {
                "cmpName":"ABC",
                 "jobTitle":"Java Developer",
                 "location":"",
                  "status":"Applied",
                  "salary":30000
                }
                """;
        mockMvc.perform(post("/jobDetail/addUser")
                        .contentType("application/json")
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.location").exists());
        verify(jobService, never()).createApplication(any(JobUser.class));
    }

    @Test
    void testStatus() throws Exception {
        String json = """
                {
                "cmpName":"ABC",
                 "jobTitle":"Java Developer",
                 "location":"Chennai",
                  "status":"",
                  "salary":30000
                }
                """;
        mockMvc.perform(post("/jobDetail/addUser")
                        .contentType("application/json")
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.status").exists());
        verify(jobService, never()).createApplication(any(JobUser.class));
    }

    @Test
    void testsalary() throws Exception {
        String json = """
                {
                "cmpName":"ABC",
                 "jobTitle":"Java Developer",
                 "location":"Chennai",
                  "status":"Applied",
                  "salary":-10000
                }
                """;
        mockMvc.perform(post("/jobDetail/addUser")
                        .contentType("application/json")
                        .content(json))
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.salary").exists());
        verify(jobService, never()).createApplication(any(JobUser.class));
    }

    @Test
    void testValidateAllTest() throws Exception {
        JobUser job = new JobUser();
        job.setId("129");
        job.setCmpName("ABC Tech");
        job.setJobTitle("Java Developer");
        job.setLocation("Chennai");
        job.setStatus("Applied");
        job.setSalary(30000);
        job.setUserId("job101");
        when(jobService.createApplication(any(JobUser.class)))
                .thenReturn(new ResponseEntity<>(job, HttpStatus.CREATED));
        String json = """
                {
                "cmpName":"ABC Tech",
                 "jobTitle":"Java Developer",
                 "location":"Chennai",
                  "status":"Applied",
                  "salary":30000
                }
                """;
        mockMvc.perform(post("/jobDetail/addUser")
                        .contentType("application/json")
                        .content(json))
                .andDo(print())
                .andExpect(status().isCreated())
                .andExpect(jsonPath("$.cmpName").value("ABC Tech"))
                .andExpect(jsonPath("$.jobTitle").value("Java Developer"));
        verify(jobService, times(1)).createApplication(any(JobUser.class));
    }

    @Test
    void getAllApplication() throws Exception {
        JobUser job1 = new JobUser();
        job1.setId("129");
        job1.setCmpName("ABC Tech");
        job1.setJobTitle("Java Developer");
        job1.setLocation("Chennai");
        job1.setStatus("Applied");
        job1.setSalary(30000);
        job1.setUserId("job101");
        JobUser job2 = new JobUser();
        job2.setId("130");
        job2.setCmpName("DEF Tech");
        job2.setJobTitle("Software Developer");
        job2.setLocation("Bangalore");
        job2.setStatus("Applied");
        job2.setSalary(40000);
        job2.setUserId("job102");
        List<JobUser> list = List.of(job1, job2);
        when(jobService.getAllUsers())
                .thenReturn(new ResponseEntity<>(list, HttpStatus.OK));
        mockMvc.perform(get("/jobDetail/getUser"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2))
                .andExpect(jsonPath("$[0].cmpName").value("ABC Tech"))
                .andExpect(jsonPath("$[1].cmpName").value("DEF Tech"));
        verify(jobService, times(1)).getAllUsers();

    }

    @Test
    void getAllApplicationById() throws Exception {
        JobUser job1 = new JobUser();
        job1.setId("129");
        job1.setCmpName("ABC Tech");
        job1.setJobTitle("Java Developer");
        job1.setLocation("Chennai");
        job1.setStatus("Applied");
        job1.setSalary(30000);
        job1.setUserId("job101");
        when(jobService.getUsersById("129"))
                .thenReturn(new ResponseEntity<>(Optional.of(job1), HttpStatus.OK));
        mockMvc.perform(get("/jobDetail/getUser/129"))
                .andDo(print())
                .andExpect(jsonPath("$.id").value("129"))
                .andExpect(jsonPath("$.cmpName").value("ABC Tech"))
                .andExpect(jsonPath("$.jobTitle").value("Java Developer"));
        verify(jobService, times(1)).getUsersById("129");

    }

    @Test
    void getApplicationByIdNot_Found() throws Exception {
        when(jobService.getUsersById("130"))
                .thenReturn(new ResponseEntity<>(Optional.empty(), HttpStatus.NOT_FOUND));
        mockMvc.perform(get("/jobDetail/getUser/130"))
                .andDo(print())
                .andExpect(status().isNotFound());
        verify(jobService, times(1)).getUsersById("130");
    }

    @Test
    void updateApplicationTest() throws Exception {
        JobUser job1 = new JobUser();
        job1.setId("129");
        job1.setCmpName("ABC Tech");
        job1.setJobTitle("Python Developer");
        job1.setLocation("Chennai");
        job1.setStatus("Selected");
        job1.setSalary(40000);
        job1.setUserId("job101");
        when(jobService.updateUser(eq("129"), any(JobUser.class)))
                .thenReturn(new ResponseEntity<>(job1, HttpStatus.OK));
        String json = """
                {
                             "cmpName":"ABC Tech",
                              "jobTitle":"Python Developer",
                             "location":"Chennai",
                              "status":"Selected",
                             "salary":40000
                }
                """;
        mockMvc.perform(put("/jobDetail/updating/129")
                        .contentType("application/json")
                        .content(json))
                .andDo(print())
                .andExpect(jsonPath("$.jobTitle").value("Python Developer"))
                .andExpect(jsonPath("$.status").value("Selected"))
                .andExpect(jsonPath("$.salary").value(40000));
        verify(jobService, times(1)).updateUser(eq("129"), any(JobUser.class));
    }

    @Test
    void updateApplicationTestNot_Found() throws Exception {
        when(jobService.updateUser(eq("999"), any(JobUser.class)))
                .thenReturn(new ResponseEntity<>(HttpStatus.NOT_FOUND));
        String json = """
                {
                             "cmpName":"ABC Tech",
                              "jobTitle":"Python Developer",
                             "location":"Chennai",
                              "status":"Selected",
                             "salary":40000
                }
                """;
        mockMvc.perform(put("/jobDetail/updating/999")
                        .contentType("application/json")
                        .content(json))
                .andDo(print())
                .andExpect(status().isNotFound());
        verify(jobService, times(1)).updateUser(eq("999"), any(JobUser.class));
    }

    @Test
    void deleteByIdTest() throws Exception {
        JobUser job1 = new JobUser();
        job1.setId("129");
        job1.setCmpName("ABC Tech");
        job1.setJobTitle("Java Developer");
        job1.setLocation("Chennai");
        job1.setStatus("Applied");
        job1.setSalary(30000);
        job1.setUserId("job101");
        when(jobService.deleteUser("129"))
                .thenReturn(new ResponseEntity<>("user deleted Successfully", HttpStatus.OK));
        mockMvc.perform(delete("/jobDetail/delete/129"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().string("user deleted Successfully"));
        verify(jobService, times(1)).deleteUser("129");
    }

    @Test
    void deleteByIdTestNot_Found() throws Exception {

        when(jobService.deleteUser("999"))
                .thenReturn(new ResponseEntity<>(HttpStatus.NOT_FOUND));
        mockMvc.perform(delete("/jobDetail/delete/999"))
                .andDo(print())
                .andExpect(status().isNotFound());
        verify(jobService, times(1)).deleteUser("999");
    }

    @Test
    void updateApplicationTestEmptyTest() throws Exception {
        String json = """
                {
                             "cmpName":"",
                              "jobTitle":"Python Developer",
                             "location":"Chennai",
                              "status":"Selected",
                             "salary":40000
                }
                """;
        mockMvc.perform(put("/jobDetail/updating/129")
                        .contentType("application/json")
                        .content(json))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.cmpName").exists());
        verify(jobService, never()).updateUser(eq("129"), any(JobUser.class));
    }

    @Test
    void createApplicationTestEmptyTest() throws Exception {
        String json = """
                {
                             "cmpName":"ABC Tech",
                              "jobTitle":"Python Developer",
                             "location":"",
                              "status":"Selected",
                             "salary":40000
                }
                """;
        mockMvc.perform(post("/jobDetail/addUser")
                        .contentType("application/json")
                        .content(json))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.location").exists());
        verify(jobService, never()).createApplication(any(JobUser.class));
    }

    @Test
    void updateApplicationNegativeSalaryTest() throws Exception {

        String json = """
                {
                    "cmpName": "ABC Tech",
                    "jobTitle": "Python Developer",
                    "location": "Chennai",
                    "status": "Selected",
                    "salary": -40000
                }
                """;

        mockMvc.perform(put("/jobDetail/updating/129")
                        .contentType("application/json")
                        .content(json))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.salary").exists());

        verify(jobService, never())
                .updateUser(eq("129"), any(JobUser.class));
    }

    @Test
    void cmpNameNotFound() throws Exception {
        String json = """
                {
                    "jobTitle": "Python Developer",
                    "location": "Chennai",
                    "status": "Selected",
                    "salary": 40000
                }
                """;
        mockMvc.perform(post("/jobDetail/addUser")
                        .contentType("application/json")
                        .content(json))
                .andDo(print())
                .andExpect(status().isBadRequest())
                .andExpect(jsonPath("$.cmpName").exists());

        verify(jobService, never())
                .createApplication(any(JobUser.class));
    }

    @Test
    void getAllExceptionTest() throws Exception {
        when(jobService.getAllUsers())
                .thenThrow(new RuntimeException("Something went wrong"));
        mockMvc.perform(get("/jobDetail/getUser"))
                .andDo(print())
                .andExpect(status().isInternalServerError())
                .andExpect(content().string("something went wrong"));
        verify(jobService, times(1)).getAllUsers();
    }

    @Test
    void getAllApplicationExceptionTest() throws Exception {

        String json = """
                {
                    "cmpName": "ABC Tech",
                    "jobTitle": "Python Developer",
                    "location": "Chennai",
                    "status": "Selected",
                    "salary": 40000
                }
                """;
        when(jobService.getAllUsers())
                .thenThrow(new RuntimeException("Database error"));
        mockMvc.perform(get("/jobDetail/getUser")
                        .contentType("application/json")
                        .content(json))
                .andDo(print())
                .andExpect(status().isInternalServerError())
                .andExpect(content().string("something went wrong"));
        verify(jobService,times(1)).getAllUsers();
    }
    @Test
    void updateApplicationExceptionTest() throws Exception {

        String json = """
                {
                    "cmpName": "ABC Tech",
                    "jobTitle": "Python Developer",
                    "location": "Chennai",
                    "status": "Selected",
                    "salary": 40000
                }
                """;
        when(jobService.updateUser(eq("129"),any(JobUser.class)))
                .thenThrow(new RuntimeException("Database error"));
        mockMvc.perform(put("/jobDetail/updating/129")
                        .contentType("application/json")
                        .content(json))
                .andDo(print())
                .andExpect(status().isInternalServerError())
                .andExpect(content().string("something went wrong"));
        verify(jobService,times(1)).updateUser(eq("129"),any(JobUser.class));
    }
    @Test
    void deleteApplicationExceptionTest() throws Exception {

        when(jobService.deleteUser("129"))
                .thenThrow(new RuntimeException("Database error"));
        mockMvc.perform(delete("/jobDetail/delete/129"))
                .andExpect(status().isInternalServerError())
                .andExpect(content().string("something went wrong"));
        verify(jobService,times(1)).deleteUser("129");
    }
    @Test
    void getUserApplicationEmptyList() throws Exception{
        when(jobService.getAllUsers())
                .thenReturn(ResponseEntity.ok(Collections.emptyList()));
        mockMvc.perform(get("/jobDetail/getUser"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$").isEmpty());

verify(jobService,times(1)).getAllUsers();
    }
//    @Test
//    void getAllUsersWithoutToken() throws Exception{
//       mockMvc.perform(get("/jobDetail/getUser"))
//               .andDo(print())
//               .andExpect(status().isUnauthorized());
//        verify(jobService,never()).getAllUsers();
//
//    }
//    @Test
//    void getAllUsersWithInvalidTokenTest() throws Exception {
//
//        mockMvc.perform(get("/jobDetail/getUser")
//                        .header("Authorization", "Bearer invalidToken123"))
//                .andDo(print())
//                .andExpect(status().isUnauthorized());
//        verify(jobService, never()).getAllUsers();
//    }
}
