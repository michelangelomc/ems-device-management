package com.yctus.sensors.device.mangement.common;

import com.fasterxml.uuid.Generators;
import com.fasterxml.uuid.impl.TimeBasedEpochRandomGenerator;
import io.hypersistence.tsid.TSID;

import java.util.UUID;

public  class IdGenerator {
    private static final TimeBasedEpochRandomGenerator uuidGenerator =
            Generators.timeBasedEpochRandomGenerator();


    private static final TSID tsIdFac = TSID.Factory.builder().build().generate();

    public IdGenerator() {
    }

    public static UUID generateId() {
        return uuidGenerator.generate();
    }

    public static TSID generateTSID() {
        return TSID.Factory.builder().build().generate();
    }
}