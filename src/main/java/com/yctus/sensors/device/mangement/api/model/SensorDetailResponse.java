package com.yctus.sensors.device.mangement.api.model;

import io.hypersistence.tsid.TSID;
import lombok.Builder;
import lombok.Data;

import java.io.Serial;
import java.io.Serializable;
import java.time.OffsetDateTime;
import java.util.UUID;

@Data
@Builder
public class SensorDetailResponse implements Serializable {

    @Serial
    private static final long serialVersionUID = -2090710875644496851L;

    private UUID id;
    private TSID sensorId;
    private OffsetDateTime registeredAt;
    private Double temperature;
}