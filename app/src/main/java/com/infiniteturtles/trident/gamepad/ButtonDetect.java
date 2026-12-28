package com.infiniteturtles.trident.gamepad;

import com.arcrobotics.ftclib.gamepad.ButtonReader;
import com.arcrobotics.ftclib.gamepad.GamepadEx;
import com.arcrobotics.ftclib.gamepad.GamepadKeys;

public class ButtonDetect extends ButtonReader {

    public ButtonDetect(GamepadEx gamepad, GamepadKeys.Button button) {
        super(gamepad, button);
    }
    public boolean isHeld(){
        return isDown();
    }
    public boolean stateChange(){
        return stateJustChanged();
    }
    public boolean pressed(){
        return wasJustPressed();
    }
    public boolean released(){
        return wasJustReleased();
    }
    public void readButton(){
        readValue();
    }

    }

