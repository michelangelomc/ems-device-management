package com.yctus.sensors.device.mangement.api.controller;

import com.yctus.sensors.device.mangement.api.model.SensorRequest;
import com.yctus.sensors.device.mangement.common.IdGenerator;
import com.yctus.sensors.device.mangement.domain.model.Sensor;
import io.hypersistence.tsid.TSID;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/sensors")
public class SensorController {

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Sensor create(@RequestBody SensorRequest sensorRqst) {
        TSID id = IdGenerator.generateTSID();
        return new Sensor(id,
                sensorRqst.getName(),
                sensorRqst.getIp(),
                sensorRqst.getLocation(),
                sensorRqst.getProtocol(),
                sensorRqst.getModel(),
                false);
    }
}
