package com.example.service;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.elasticsearch.core.SearchResponse;
import co.elastic.clients.elasticsearch._types.SortOrder;
import co.elastic.clients.elasticsearch._types.query_dsl.*;
import co.elastic.clients.json.JsonData;
import com.example.model.LogMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;
import java.util.stream.Collectors;

@Service
public class ElasticsearchService {

    @Autowired
    private ElasticsearchClient client;

    public List<LogMessage> search(
            String level,
            String service,
            String keyword,
            String fromTime,
            String toTime,
            int page,
            int size
    ) {

        try {

            BoolQuery.Builder bool = new BoolQuery.Builder();

            // ✅ level (exact match)
            if (level != null && !level.isEmpty()) {
                bool.must(m -> m.term(t -> t.field("level").value(level)));
            }

            // ✅ service (exact match)
            if (service != null && !service.isEmpty()) {
                bool.must(m -> m.term(t -> t.field("service").value(service)));
            }

            // ✅ full-text search
            if (keyword != null && !keyword.isEmpty()) {
                bool.must(m -> m.match(t -> t.field("message").query(keyword)));
            }

            // 🔥 IMPORTANT FIX → use @timestamp
            if (fromTime != null && toTime != null) {
                bool.must(m -> m.range(r -> r
                        .field("@timestamp")
                        .gte(JsonData.of(fromTime))
                        .lte(JsonData.of(toTime))
                ));
            }

            Query query = bool.build()._toQuery();

            SearchResponse<LogMessage> response = client.search(s -> s
                            .index("logs-*")
                            .query(query)
                            .from(page * size)   // pagination
                            .size(size)
                            .sort(sort -> sort
                                    .field(f -> f.field("@timestamp")
                                            .order(SortOrder.Desc))) // latest first
                    ,
                    LogMessage.class
            );

            return response.hits().hits().stream()
                    .map(hit -> hit.source())
                    .filter(Objects::nonNull)
                    .collect(Collectors.toList());

        } catch (Exception e) {
            e.printStackTrace();
            return List.of();
        }
    }
}