package com.educonnect.notificationservice;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.client.discovery.EnableDiscoveryClient;

@SpringBootApplication
@EnableDiscoveryClient
public class NotificationServiceApplication {
    private static final Logger logger = LoggerFactory.getLogger(NotificationServiceApplication.class);
    public static void main(String[] args) {
        SpringApplication.run(NotificationServiceApplication.class, args);
        logger.info("EduConnect Notification Service started successfully on port 8088");
    }
}
