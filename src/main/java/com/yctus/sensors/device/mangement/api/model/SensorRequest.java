package com.yctus.sensors.device.mangement.api.model;

import lombok.Data;

@Data
public class SensorRequest {
    private String name;
    private String ip;
    private String location;
    private String protocol;
    private String model;
    private Boolean enable;
}
