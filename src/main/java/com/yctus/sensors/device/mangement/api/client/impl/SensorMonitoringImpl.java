package com.yctus.sensors.device.mangement.api.client.impl;

import com.yctus.sensors.device.mangement.api.client.RestClientFactory;
import com.yctus.sensors.device.mangement.api.client.SensorMonitoring;
import io.hypersistence.tsid.TSID;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

import java.io.Serial;
import java.io.Serializable;

@Component
public class SensorMonitoringImpl implements SensorMonitoring, Serializable {

    @Serial
    private static final long serialVersionUID = -5404152572040340883L;

    private final RestClient requestApi;

    public SensorMonitoringImpl(RestClientFactory restClientFactory) {
        this.requestApi = restClientFactory.temperatureMonitoringClient();
    }

    @Override
    public void enableMonitoring(TSID id) {
        requestApi
                .put()
                .uri("/api/sensors/{id}/monitoring/enable", id)
                .retrieve()
                .toBodilessEntity();
    }

    @Override
    public void disableMonitoring(TSID id) {
        requestApi
                .delete()
                .uri("/api/sensors/{id}/monitoring/enable", id)
                .retrieve()
                .toBodilessEntity();
    }
}
