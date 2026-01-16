package com.yctus.sensors.device.mangement.domain.repository;

import com.yctus.sensors.device.mangement.domain.model.Sensor;
import com.yctus.sensors.device.mangement.domain.model.SensorId;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SensorRepository extends JpaRepository<Sensor, SensorId> {

}
