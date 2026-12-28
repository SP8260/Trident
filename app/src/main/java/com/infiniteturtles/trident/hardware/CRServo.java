package com.infiniteturtles.trident.hardware;

import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class CRServo {

    private final com.qualcomm.robotcore.hardware.CRServo servo;

    public CRServo(HardwareMap hMap, String id) {
        this.servo = hMap.get(com.qualcomm.robotcore.hardware.CRServo.class, id);
    }
    public CRServo invert(boolean isInverted){
        if (isInverted){
            servo.setDirection(DcMotorSimple.Direction.REVERSE);
        } else {
            servo.setDirection(DcMotorSimple.Direction.FORWARD);
        }
        return this;
    }
    public void power(double speed){
        servo.setPower(speed);
    }
    public void stop(){
        servo.setPower(0.0);
    }
    public double getPower(){
        return servo.getPower();
    }
}