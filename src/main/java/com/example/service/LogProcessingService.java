package com.example.service;

import com.example.model.LogMessage;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class LogProcessingService {

    public LogMessage process(String level, String logger, String message) {

        // ❌ filter DEBUG
        if ("DEBUG".equalsIgnoreCase(level)) return null;

        LogMessage log = new LogMessage();

        log.setTimestamp(LocalDateTime.now().toString());
        log.setService("payment-service");
        log.setLevel(level);
        log.setMessage(message);
        log.setTraceId(Thread.currentThread().getName());
        log.setEndpoint("/test");
        log.setResponseTime(0);
        log.setStatusCode(200);

        return log;
    }
}