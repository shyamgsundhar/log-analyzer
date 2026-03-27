package com.example.controller;

import com.example.model.LogMessage;
import com.example.service.ElasticsearchService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/logs")
public class SearchController {

    @Autowired
    private ElasticsearchService service;

    @GetMapping
    public List<LogMessage> search(
            @RequestParam(value = "level", required = false) String level,
            @RequestParam(value = "serviceName", required = false) String serviceName,
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "fromTime", required = false) String fromTime,
            @RequestParam(value = "toTime", required = false) String toTime,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size
    ) {
        return service.search(level, serviceName, keyword, fromTime, toTime, page, size);
    }
}