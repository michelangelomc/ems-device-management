package com.yctus.sensors.device.mangement.api.client.client;

import io.hypersistence.tsid.TSID;

public interface SensorMonitoring {
    void enableMonitoring(TSID id);

    void disableMonitoring(TSID id);
}
