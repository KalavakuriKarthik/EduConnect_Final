package com.educonnect.courseservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class CourseServiceApplication {
    private static final Logger logger = LoggerFactory.getLogger(CourseServiceApplication.class);
    public static void main(String[] args) {
        SpringApplication.run(CourseServiceApplication.class, args);
        logger.info("EduConnect Course Service started successfully on port 8086");
    }
}
