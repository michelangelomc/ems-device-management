package com.yctus.sensors.device.mangement.api.client;

import com.yctus.sensors.device.mangement.api.model.SensorDetailResponse;
import io.hypersistence.tsid.TSID;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.service.annotation.DeleteExchange;
import org.springframework.web.service.annotation.GetExchange;
import org.springframework.web.service.annotation.HttpExchange;
import org.springframework.web.service.annotation.PutExchange;

@HttpExchange("/api/sensors/{id}/monitoring")
public interface SensorMonitoring {

    @PutExchange("/enable")
    void enableMonitoring(@PathVariable TSID id);

    @DeleteExchange("/enable")
    void disableMonitoring(@PathVariable TSID id);

    @GetExchange
    SensorDetailResponse getSensorDetails(@PathVariable TSID id);
}
