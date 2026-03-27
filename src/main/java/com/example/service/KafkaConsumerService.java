package com.example.service;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.IndexRequest;
import com.example.model.LogMessage;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    @Autowired
    private ElasticsearchClient elasticsearchClient;

    private final ObjectMapper objectMapper = new ObjectMapper();

    @KafkaListener(topics = "app-log", groupId = "log-group")
    public void consume(String message) {

        try {
            // JSON → Object
            LogMessage log = objectMapper.readValue(message, LogMessage.class);

            // 🔥 time-based index
            String indexName = "logs-" + log.getTimestamp().substring(0, 10);

            IndexRequest<LogMessage> request = IndexRequest.of(i -> i
                    .index(indexName)
                    .document(log)
            );

            elasticsearchClient.index(request);

            System.out.println("✅ Stored in ES: " + indexName);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}