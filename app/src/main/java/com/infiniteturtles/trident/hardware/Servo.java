package com.infiniteturtles.trident.hardware;

import androidx.annotation.NonNull;

import com.arcrobotics.ftclib.hardware.ServoEx;
import com.arcrobotics.ftclib.hardware.SimpleServo;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.AngleUnit;

import java.util.HashMap;
import java.util.Map;

public class Servo implements ServoEx {
    private final SimpleServo servo;
    private final Map<String, Double> presets = new HashMap<>();
    public Servo(@NonNull HardwareMap hMap, String id){
        this.servo = new SimpleServo(hMap, id, 0,180);
    }
    public Servo(@NonNull HardwareMap hMap, String id, double minAngle, double maxAngle){
        this.servo = new SimpleServo(hMap,id,minAngle,maxAngle);
    }

    //<editor-fold desc="Abstract FTCLib Methods">
    @Override
    public void rotateByAngle(double angle, AngleUnit angleUnit) {

    }

    @Override
    public void rotateByAngle(double degrees) {

    }

    @Override
    public void turnToAngle(double angle, AngleUnit angleUnit) {

    }

    @Override
    public void turnToAngle(double degrees) {

    }

    @Override
    public void rotateBy(double position) {

    }

    @Override
    public void setPosition(double position) {

    }

    @Override
    public void setRange(double min, double max, AngleUnit angleUnit) {

    }

    @Override
    public void setRange(double min, double max) {

    }

    @Override
    public void setInverted(boolean isInverted) {

    }

    @Override
    public boolean getInverted() {
        return false;
    }

    @Override
    public double getPosition() {
        return 0;
    }

    @Override
    public double getAngle(AngleUnit angleUnit) {
        return 0;
    }

    @Override
    public double getAngle() {
        return 0;
    }

    @Override
    public void disable() {

    }

    @Override
    public String getDeviceType() {
        return "";
    }
    //</editor-fold>

    public Servo range(double min, double max){
        setRange(min,max);
        return this;
    }
    public Servo invert(boolean isInverted){
        setInverted(isInverted);
        return this;
    }
    public Servo addPreset(String name, double pos){
        presets.put(name.toUpperCase(), pos);
        return this;
    }
    public double getPos(){
        return getPosition();
    }
    public void goTo(double pos){
        setPosition(pos);
    }
    public void goTo(String presetName){
        Double target = presets.get(presetName.toUpperCase());
        if (target != null){
            setPosition(target);
        } else {
            throw new IllegalArgumentException("Preset "+presetName+" not found.");
        }
    }
    public void rotPos(double pos){
        rotateBy(pos);
    }
    public void rotAngle(double angle){
        rotateByAngle(angle);
    }
    public void goToAngle(double angle){
        turnToAngle(angle);
    }

}
