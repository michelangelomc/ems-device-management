package com.yctus.sensors.device.mangement.api.controller;

import com.yctus.sensors.device.mangement.api.client.SensorMonitoring;
import com.yctus.sensors.device.mangement.api.model.SensorDetailResponse;
import com.yctus.sensors.device.mangement.api.model.SensorRequest;
import com.yctus.sensors.device.mangement.api.model.SensorResponse;
import com.yctus.sensors.device.mangement.common.IdGenerator;
import com.yctus.sensors.device.mangement.domain.model.Sensor;
import com.yctus.sensors.device.mangement.domain.model.SensorId;
import com.yctus.sensors.device.mangement.domain.repository.SensorRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.web.PageableDefault;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("api/sensors")
@RequiredArgsConstructor
public class SensorController {

    private final SensorRepository sensorRepository;
    private final SensorMonitoring sensorMonitoring;

    @GetMapping
    public Page<SensorResponse> search(@PageableDefault Pageable pageable) {
        Page<Sensor> sensors = sensorRepository.findAll(pageable);
        return sensors.map(this::convertSensor);

    }

    @GetMapping("{id}")
    public SensorResponse getById(@PathVariable long id) {
        Sensor sensor = sensorRepository.findById(new SensorId(id))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));
        return convertSensor(sensor);
    }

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
                .enable(sensorRest.getEnable())
                .build();

        sensor = sensorRepository.saveAndFlush(sensor);

        return convertSensor(sensor);
    }

    @PutMapping("{id}")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public SensorResponse put(@RequestBody SensorRequest sensorRest, @PathVariable long id) {
        Sensor sensor = sensorRepository.findById(new SensorId(id))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        getSensorUpdate(sensorRest, sensor);

        sensor = sensorRepository.saveAndFlush(sensor);

        return convertSensor(sensor);
    }

    @PutMapping("{id}/enable")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public SensorResponse enable(@PathVariable long id) {
        Sensor sensor = sensorRepository.findById(new SensorId(id))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        if (Boolean.TRUE.equals(sensor.getEnable()))
            throw new ResponseStatusException(HttpStatus.UNPROCESSABLE_CONTENT);

        sensor.setEnable(true);
        sensor = sensorRepository.saveAndFlush(sensor);
        sensorMonitoring.enableMonitoring(sensor.getId().getId());

        return convertSensor(sensor);
    }

    @PutMapping("{id}/disable")
    @ResponseStatus(HttpStatus.ACCEPTED)
    public SensorResponse disable(@PathVariable long id) {
        Sensor sensor = sensorRepository.findById(new SensorId(id))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        sensor.setEnable(false);
        sensor = sensorRepository.saveAndFlush(sensor);

        sensorMonitoring.disableMonitoring(sensor.getId().getId());

        return convertSensor(sensor);
    }


    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public String delete(@PathVariable long id) {
        Sensor sensor = sensorRepository.findById(new SensorId(id))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        sensorRepository.delete(sensor);
        sensorMonitoring.disableMonitoring(sensor.getId().getId());

        return id + "has Deleted ;)!!";
    }

    @GetMapping("{id}/detail")
    public SensorDetailResponse getOneById(@PathVariable long id) {
        Sensor sensor = sensorRepository.findById(new SensorId(id))
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND));

        return sensorMonitoring.getSensorDetails(sensor.getId().getId());
    }

    private static void getSensorUpdate(SensorRequest sensorRest, Sensor sensor) {
        sensor.setName(sensorRest.getName());
        sensor.setIp(sensorRest.getIp());
        sensor.setLocation(sensorRest.getLocation());
        sensor.setProtocol(sensorRest.getProtocol());
        sensor.setModel(sensorRest.getModel());
        sensor.setEnable(sensorRest.getEnable());
    }

    private SensorResponse convertSensor(Sensor sensor) {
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
