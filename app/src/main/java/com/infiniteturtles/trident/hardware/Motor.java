package com.infiniteturtles.trident.hardware;

import androidx.annotation.NonNull;

import com.arcrobotics.ftclib.hardware.motors.MotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Motor extends MotorEx {
    public Motor(@NonNull HardwareMap hMap, String id) {
        super(hMap, id);
    }
    public Motor invert(boolean isInverted){
        if (isInverted){
            setInverted(true);
        } else {
            setInverted(false);
        }
        return this;
    }
    public Motor brake(){
        setZeroPowerBehavior(ZeroPowerBehavior.BRAKE);
        return this;
    }
    public Motor coast(){
        setZeroPowerBehavior(ZeroPowerBehavior.FLOAT);
        return this;
    }
    public Motor stop(){
        stopMotor();
        return this;
    }
    public double ticks(){
        return getCurrentPosition();
    }
    public void reset(){
        resetEncoder();
    }
    public void power(double speed){
        set(speed);
    }
}
