package com.yctus.sensors.device.mangement.domain.model;

import com.yctus.sensors.device.mangement.api.config.jackson.TsIdToStringSerial;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import io.hypersistence.tsid.TSID;


public class Sensor {
    @JsonSerialize(using = TsIdToStringSerial.class)
    private TSID id;
    private String name;
    private String ip;
    private String location;
    private String protocol;
    private String model;
    private Boolean enable;

    public Sensor(TSID id, String name, String ip, String location, String protocol, String model, Boolean enable) {
        this.id = id;
        this.name = name;
        this.ip = ip;
        this.location = location;
        this.protocol = protocol;
        this.model = model;
        this.enable = enable;
    }

    public TSID getId() {
        return id;
    }

    public void setId(TSID id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getProtocol() {
        return protocol;
    }

    public void setProtocol(String protocol) {
        this.protocol = protocol;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Boolean getEnable() {
        return enable;
    }

    public void setEnable(Boolean enable) {
        this.enable = enable;
    }

    @Override
    public String toString() {
        return "Sensor{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", ip='" + ip + '\'' +
                ", location='" + location + '\'' +
                ", protocol='" + protocol + '\'' +
                ", model='" + model + '\'' +
                ", enable='" + enable.toString() + '\'' +
                '}';
    }
}
