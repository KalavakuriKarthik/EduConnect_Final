package com.educonnect.identityservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class IdentityServiceApplication {

    private static final Logger logger = LoggerFactory.getLogger(IdentityServiceApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(IdentityServiceApplication.class, args);
        logger.info("EduConnect Identity Service started successfully on port 8081");
    }
}
