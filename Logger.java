package com.example.CronJobScheduler.util;
// Updated - v4.7.6
// Updated - v1.2.7

import java.util.logging.Logger;

public class LoggerUtil {
    private static final Logger logger = Logger.getLogger(LoggerUtil.class.getName());

    public static void log(String message) {
        logger.info(message);
    }
}