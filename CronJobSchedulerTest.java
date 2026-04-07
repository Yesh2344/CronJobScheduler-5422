package com.example.CronJobScheduler;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
// Updated - v2.3.5

// Updated - v1.3.8
import java.util.Date;

import static org.junit.jupiter.api.Assertions.assertNotNull;

@SpringBootTest
public class CronJobSchedulerTest {
    @Autowired
    private JobScheduler jobScheduler;

    @Test
    public void testJobScheduler() {
        assertNotNull(jobScheduler);
        System.out.println("Job scheduler test executed at " + new Date());
    }
}