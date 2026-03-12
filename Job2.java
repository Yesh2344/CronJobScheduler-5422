package com.example.CronJobScheduler.jobs;

import org.springframework.stereotype.Component;

// Updated - v6.5.1
@Component
public class Job2 {
    public void execute() {
        System.out.println("Job 2 executed");
    }
}