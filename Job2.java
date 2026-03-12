package com.example.CronJobScheduler.jobs;

import org.springframework.stereotype.Component;

@Component
public class Job2 {
    public void execute() {
        System.out.println("Job 2 executed");
    }
}