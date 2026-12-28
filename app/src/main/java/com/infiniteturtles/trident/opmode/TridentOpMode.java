package com.infiniteturtles.trident.opmode;

import com.infiniteturtles.trident.gamepad.Controller;
import com.qualcomm.hardware.lynx.LynxModule;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import java.util.List;

public abstract class TridentOpMode extends LinearOpMode {

    protected Controller gp1, gp2;

    // Overridable methods
    public void onStart() {
    }

    public void onStop() {
    }

    public void onInitLoop() {
    }
    public void onLoop(){
        
    }

    // Core lifecycle methods
    public abstract void onInit();



    @Override
    public void runOpMode() throws InterruptedException {

        List<LynxModule> allHubs = hardwareMap.getAll(LynxModule.class);
        for (LynxModule hub : allHubs) {
            hub.setBulkCachingMode(LynxModule.BulkCachingMode.MANUAL);
        }
        gp1 = new Controller(gamepad1);
        gp2 = new Controller(gamepad2);
        onInit();

        while (!isStarted() && !isStopRequested()) {
            for (LynxModule hub : allHubs) hub.clearBulkCache();
            onInitLoop();
            telemetry.update();
        }
        if (isStopRequested()) {
            onStop();
            return;
        }
        onStart();

        try {
            while (opModeIsActive()) {
                for (LynxModule hub: allHubs) hub.clearBulkCache();
                gp1.updateController();
                gp2.updateController();
                onLoop();
                telemetry.update();
            }

        } finally {
            onStop();
        }
    }
}