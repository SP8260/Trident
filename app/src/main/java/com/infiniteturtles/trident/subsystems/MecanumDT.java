package com.infiniteturtles.trident.subsystems;

import com.infiniteturtles.trident.hardware.Motor;
import com.infiniteturtles.trident.sensors.Gyro;

public class MecanumDT {
    private final Motor fl, fr, bl, br;
    private Gyro imu;
    private double speedMultiplier = 1.0;
    public MecanumDT(Motor fl, Motor fr, Motor bl, Motor br){
        this.fl = fl;
        this.fr = fr;
        this.bl = bl;
        this.br = br;

    }
    public MecanumDT(Motor fl, Motor fr, Motor bl, Motor br, Gyro gyro){
        this.fl = fl;
        this.fr = fr;
        this.bl = bl;
        this.br = br;
        this.imu = gyro;
    }

    public MecanumDT speed(double speed){
        this.speedMultiplier = speed;
        return this;
    }
    public void driveBotCentric(double forward, double strafe, double turn) {

        double flPower = forward + strafe + turn;
        double frPower = forward - strafe - turn;
        double blPower = forward - strafe + turn;
        double brPower = forward + strafe - turn;

        double max = Math.max(1.0, Math.max(Math.abs(flPower),
                Math.max(Math.abs(frPower), Math.max(Math.abs(blPower), Math.abs(brPower)))));

        fl.power((flPower / max)*speedMultiplier);
        fr.power((frPower / max)*speedMultiplier);
        bl.power((blPower / max)*speedMultiplier);
        br.power((brPower / max)*speedMultiplier);
    }
    public void driveFieldCentric(double forward, double strafe, double turn){
        if (imu == null){
            throw new IllegalStateException("Gyro is required for field centric drive");
        }
        double heading = Math.toRadians(imu.hdg());
        double rotStrafe = strafe * Math.cos(-heading) - forward * Math.sin(-heading);
        double rotForward = strafe * Math.sin(-heading) + forward * Math.cos(-heading);

        driveBotCentric(rotForward,rotStrafe,turn);
    }
    public void resetHdg(){
        if (imu != null){
            imu.reset();
        }
    }
    public void stop() {
        fl.power(0.0);
        fr.power(0.0);
        bl.power(0.0);
        br.power(0.0);
    }

}
