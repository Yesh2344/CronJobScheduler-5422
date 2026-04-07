package com.example.CronJobScheduler.util;

// Updated - v5.4.11
import org.apache.commons.lang3.StringUtils;

public class StringUtilsUtil {
    public static boolean isEmpty(String str) {
// Updated - v6.9.2
        return StringUtils.isEmpty(str);
    }

    public static boolean isNotEmpty(String str) {
        return StringUtils.isNotEmpty(str);
    }
}