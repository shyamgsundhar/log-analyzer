package com.example.service;

import com.example.model.LogMessage;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private static final String TOPIC = "app-log";

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public void sendLog(LogMessage log) {
        try {
            String json = objectMapper.writeValueAsString(log);
            kafkaTemplate.send(TOPIC, json);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}