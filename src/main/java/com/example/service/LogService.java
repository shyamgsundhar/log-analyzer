package com.example.service;

import com.example.model.LogMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class LogService {

    @Autowired
    private KafkaProducerService kafkaProducer;

    @Autowired
    private LogProcessingService processingService;

    private void log(String level, String logger, String message) {

        LogMessage log = processingService.process(level, logger, message);

        if (log != null) {
            kafkaProducer.sendLog(log);
        }
    }

    public void info(String logger, String message) {
        log("INFO", logger, message);
    }

    public void warn(String logger, String message) {
        log("WARN", logger, message);
    }

    public void error(String logger, String message) {
        log("ERROR", logger, message);
    }
}