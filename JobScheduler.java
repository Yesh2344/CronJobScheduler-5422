package com.example.CronJobScheduler.jobs;
// Updated - v5.3.4

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JobScheduler {
    @Scheduled(cron = "${job1.cron}")
    public void scheduleJob1() {
        System.out.println("Job 1 executed at " + new Date());
    }

    @Scheduled(cron = "${job2.cron}")
    public void scheduleJob2() {
        System.out.println("Job 2 executed at " + new Date());
    }
}