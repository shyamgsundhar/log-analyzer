package com.example.config;

import org.springframework.context.annotation.*;
import org.springframework.kafka.annotation.EnableKafka;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

@Configuration
@EnableWebMvc
@EnableKafka   // 🔥 enables @KafkaListener
@ComponentScan(basePackages = "com.example")
public class WebConfig {
}