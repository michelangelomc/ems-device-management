package com.yctus.sensors.device.mangement.api.client;


import com.yctus.sensors.device.mangement.api.client.exception.SensorMonitoringClientException;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.client.ClientHttpRequestFactory;
import org.springframework.http.client.SimpleClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.time.Duration;

@Component
@RequiredArgsConstructor
public class RestClientFactory {

    private final RestClient.Builder builder;
    private static final String URI = "http://localhost:8082";

    public RestClient temperatureMonitoringClient() {
        return builder
                .baseUrl(URI)
                .requestFactory(generateClientHttpRequestFactory())
                .defaultStatusHandler(HttpStatusCode::isError, (request, response) -> {
                    throw new SensorMonitoringClientException();
                })
                .build();
    }

    private ClientHttpRequestFactory generateClientHttpRequestFactory() {
        SimpleClientHttpRequestFactory clientHttpRequestFactory = new SimpleClientHttpRequestFactory();
        clientHttpRequestFactory.setConnectTimeout(Duration.ofSeconds(5));
        clientHttpRequestFactory.setReadTimeout(Duration.ofSeconds(3));
        return clientHttpRequestFactory;
    }
}
