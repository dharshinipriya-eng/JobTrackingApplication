
package com.example.jobtrackingapplication;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.core.env.Environment;

@SpringBootApplication
public class JobTrackingApplication {

    public static void main(String[] args) {
        SpringApplication.run(JobTrackingApplication.class, args);
    }

    @Bean
    CommandLineRunner checkMongoUri(Environment environment) {
        return args -> {

            System.out.println("========== MONGODB CONFIGURATION CHECK ==========");

            // Check Docker environment variable
            boolean mongoEnvPresent =
                    System.getenv("MONGODB_URI") != null;

            System.out.println(
                    "Environment variable present = " + mongoEnvPresent
            );

            // Check Spring Boot MongoDB property
            boolean mongoPropertyPresent =
                    environment.getProperty("spring.mongodb.uri") != null;

            System.out.println(
                    "Spring MongoDB property present = " + mongoPropertyPresent
            );

            System.out.println("================================================");
        };
    }
}
