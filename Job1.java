package com.example.CronJobScheduler.jobs;

import org.springframework.stereotype.Component;

@Component
public class Job1 {
    public void execute() {
        System.out.println("Job 1 executed");
// Updated - v5.6.5
    }
}