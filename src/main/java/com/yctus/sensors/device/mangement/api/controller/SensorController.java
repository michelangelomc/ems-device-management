package com.yctus.sensors.device.mangement.api.controller;

import com.yctus.sensors.device.mangement.api.model.SensorRequest;
import com.yctus.sensors.device.mangement.api.model.SensorResponse;
import com.yctus.sensors.device.mangement.common.IdGenerator;
import com.yctus.sensors.device.mangement.domain.model.Sensor;
import com.yctus.sensors.device.mangement.domain.model.SensorId;
import com.yctus.sensors.device.mangement.domain.repository.SensorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/sensors")
@RequiredArgsConstructor
public class SensorController {

    private final SensorRepository sensorRepository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public SensorResponse create(@RequestBody SensorRequest sensorRest) {
        SensorId id = new SensorId(IdGenerator.generateTSID());
        Sensor sensor = Sensor.builder()
                .id(id)
                .name(sensorRest.getName())
                .ip(sensorRest.getIp())
                .location(sensorRest.getLocation())
                .protocol(sensorRest.getProtocol())
                .model(sensorRest.getModel())
                .enable(false)
                .build();

        sensor = sensorRepository.saveAndFlush(sensor);

        return SensorResponse.builder()
                .id(sensor.getId().getId())
                .name(sensor.getName())
                .ip(sensor.getIp())
                .location(sensor.getLocation())
                .protocol(sensor.getProtocol())
                .model(sensor.getModel())
                .active(sensor.getEnable())
                .build();
    }
}
