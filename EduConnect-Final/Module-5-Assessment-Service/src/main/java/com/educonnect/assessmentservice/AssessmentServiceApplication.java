package com.educonnect.assessmentservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class AssessmentServiceApplication {

    private static final Logger logger = LoggerFactory.getLogger(AssessmentServiceApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(AssessmentServiceApplication.class, args);
        logger.info("EduConnect Assessment Service started successfully on port 8084");
    }
}
