package com.example.config;

import co.elastic.clients.elasticsearch.ElasticsearchClient;
import co.elastic.clients.transport.rest_client.RestClientTransport;
import co.elastic.clients.json.jackson.JacksonJsonpMapper;
import org.elasticsearch.client.RestClient;
import org.apache.http.HttpHost;
import org.apache.http.auth.*;
import org.apache.http.impl.client.BasicCredentialsProvider;
import org.apache.http.impl.nio.client.HttpAsyncClientBuilder;
import org.apache.http.ssl.SSLContexts;
import org.apache.http.conn.ssl.NoopHostnameVerifier;
import org.springframework.context.annotation.*;

import javax.net.ssl.SSLContext;

@Configuration
public class ElasticsearchConfig {

    @Bean
    public ElasticsearchClient elasticsearchClient() throws Exception {


        BasicCredentialsProvider creds = new BasicCredentialsProvider();
        creds.setCredentials(
                AuthScope.ANY,
                new UsernamePasswordCredentials("elastic", "+DVflRqqlhhwPSpxXXQh") // 🔥 change this
        );

        SSLContext sslContext = SSLContexts.custom()
                .loadTrustMaterial(null, (cert, authType) -> true)
                .build();

        RestClient restClient = RestClient.builder(
                new HttpHost("localhost", 9200, "https")
        ).setHttpClientConfigCallback((HttpAsyncClientBuilder httpClientBuilder) ->
                httpClientBuilder
                        .setDefaultCredentialsProvider(creds)
                        .setSSLContext(sslContext)
                        .setSSLHostnameVerifier(NoopHostnameVerifier.INSTANCE)
        ).build();

        RestClientTransport transport =
                new RestClientTransport(restClient, new JacksonJsonpMapper());

        return new ElasticsearchClient(transport);
    }
}