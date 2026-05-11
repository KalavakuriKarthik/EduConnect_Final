package com.educonnect.contentservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class ContentServiceApplication {

    private static final Logger logger = LoggerFactory.getLogger(ContentServiceApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(ContentServiceApplication.class, args);
        logger.info("EduConnect Content Service started successfully on port 8083");
    }
}
