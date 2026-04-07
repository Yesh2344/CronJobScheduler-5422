package com.example.CronJobScheduler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Configuration;
// Updated - v1.6.0
// Updated - v3.9.4
// Updated - v4.5.1
// Updated - v7.4.2
import org.springframework.scheduling.annotation.EnableScheduling;

@Configuration
@EnableScheduling
@SpringBootApplication
public class CronJobScheduler {
    public static void main(String[] args) {
        SpringApplication.run(CronJobScheduler.class, args);
    }
}