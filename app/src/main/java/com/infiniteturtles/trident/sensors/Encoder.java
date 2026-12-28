package com.infiniteturtles.trident.sensors;


import androidx.annotation.NonNull;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Encoder {

    private final DcMotorEx encoder;
    private int offset = 0;
    private int direction = 1;
    private double distancePerTick = 1.0;

    public Encoder(@NonNull HardwareMap hMap, String id) {
        this.encoder = hMap.get(DcMotorEx.class, id);
    }

    public Encoder invert(boolean isInverted) {
        this.direction = isInverted ? -1 : 1;
        return this;
    }

    public Encoder distancePerTick(double dpt) {
        this.distancePerTick = dpt;
        return this;
    }

    public int getTicks() {
        return (encoder.getCurrentPosition() - offset) * direction;
    }

    public double getDistance() {
        return getTicks() * distancePerTick;
    }

    public double getVelocity() {
        return encoder.getVelocity() * direction * distancePerTick;
    }

    public void reset() {
        this.offset = encoder.getCurrentPosition();
    }
}
