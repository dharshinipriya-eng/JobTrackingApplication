package com.example.jobtrackingapplication.entity;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.PositiveOrZero;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
@Data
@AllArgsConstructor
@NoArgsConstructor
@Document(collection="applications")
public class JobUser {
    @Id
    private String id;
    @NotBlank(message="company name should not be in blank")
    private String cmpName;
    @NotBlank(message="job title should not be in blank")
    private String jobTitle;
    @NotBlank(message="location should not be in blank")
    private String location;
    @NotBlank(message="status should not be in blank")
    private String status;
    @NotNull(message="salary should not be in empty")
    @PositiveOrZero(message="salary cannot be negative")
    private double salary;
    private String userId;
}
