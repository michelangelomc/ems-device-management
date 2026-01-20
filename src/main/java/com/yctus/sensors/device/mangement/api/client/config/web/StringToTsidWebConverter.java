package com.yctus.sensors.device.mangement.api.client.config.web;

import io.hypersistence.tsid.TSID;
import org.springframework.core.convert.converter.Converter;


public class StringToTsidWebConverter implements Converter<String, TSID> {
    @Override
    public TSID convert(String source) {
        return TSID.from(source);
    }
}
