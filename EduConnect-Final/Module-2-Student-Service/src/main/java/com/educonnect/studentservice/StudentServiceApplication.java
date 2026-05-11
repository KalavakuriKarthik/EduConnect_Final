package com.educonnect.studentservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class StudentServiceApplication {
    private static final Logger logger = LoggerFactory.getLogger(StudentServiceApplication.class);
    public static void main(String[] args) {
        SpringApplication.run(StudentServiceApplication.class, args);
        logger.info("EduConnect Student Service started successfully on port 8082");
    }
}
