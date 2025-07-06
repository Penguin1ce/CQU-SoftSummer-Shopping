package com.example.util;

import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

@Component("timeUtil")
public class TimeUtil {
    public String format(LocalDateTime time, String pattern) {
        if (time == null) return "";
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern(pattern);
        return formatter.format(time);
    }
}