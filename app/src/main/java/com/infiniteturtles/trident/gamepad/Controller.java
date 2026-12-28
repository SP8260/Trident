package com.infiniteturtles.trident.gamepad;

import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;
import com.qualcomm.robotcore.hardware.Gamepad;

public class Controller {
    private final GamepadEx gp;
    public final ButtonDetect a,b,x,y,dpad_up,dpad_down,dpad_left,dpad_right, bumper_l, bumper_r;
    private double deadzone = 0.05;


    public Controller(Gamepad gamepad){
        this.gp = new GamepadEx(gamepad);
        this.a = new ButtonDetect(gp, GamepadKeys.Button.A);
        this.b = new ButtonDetect(gp, GamepadKeys.Button.B);
        this.x = new ButtonDetect(gp, GamepadKeys.Button.X);
        this.y = new ButtonDetect(gp, GamepadKeys.Button.Y);
        this.dpad_up = new ButtonDetect(gp, GamepadKeys.Button.DPAD_UP);
        this.dpad_down = new ButtonDetect(gp, GamepadKeys.Button.DPAD_DOWN);
        this.dpad_left = new ButtonDetect(gp, GamepadKeys.Button.DPAD_LEFT);
        this.dpad_right = new ButtonDetect(gp, GamepadKeys.Button.DPAD_RIGHT);
        this.bumper_l = new ButtonDetect(gp, GamepadKeys.Button.LEFT_BUMPER);
        this.bumper_r = new ButtonDetect(gp, GamepadKeys.Button.RIGHT_BUMPER);
    }
    public Controller deadzone(double deadzone){
        this.deadzone = deadzone;
        return this;
    }
    private double applyDeadzone(double value){
        if (Math.abs(value) < deadzone){
            return 0.0;
        } else {
            return value;
        }
    }
    public double getLeftX(){
        return applyDeadzone(gp.getLeftX());
    }
    public double getLeftY(){
        return applyDeadzone(gp.getLeftY());
    }
    public double getRightX(){
        return applyDeadzone(gp.getRightX());
    }
    public double getRightY(){
        return applyDeadzone(gp.getRightY());
    }
    public void updateController(){
        a.readButton();
        b.readButton();
        x.readButton();
        y.readButton();
        dpad_up.readButton();
        dpad_down.readButton();
        dpad_left.readButton();
        dpad_right.readButton();
        bumper_l.readButton();
        bumper_r.readButton();
    }

}

