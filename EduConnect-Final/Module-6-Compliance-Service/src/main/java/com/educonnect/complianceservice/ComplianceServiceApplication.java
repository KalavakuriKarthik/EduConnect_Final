package com.educonnect.complianceservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ComplianceServiceApplication {

    private static final Logger logger = LoggerFactory.getLogger(ComplianceServiceApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(ComplianceServiceApplication.class, args);
        logger.info("EduConnect Compliance Service started successfully on port 8085");
    }
}
