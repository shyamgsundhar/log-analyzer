package com.example.controller;

import com.example.service.LogService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class LogController {

    @Autowired
    private LogService logService;

    @GetMapping("/test")
    public String test() {

        logService.info("HomeController", "API hit");
        logService.warn("HomeController", "Something suspicious");
        logService.error("HomeController", "Something failed");

        return "Logs sent to Kafka ✅";
    }
}