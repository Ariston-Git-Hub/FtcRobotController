package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

@TeleOp
class TheFirstTestThingyThing extends OpMode {

    @Override
    public void init() {
        telemetry.addData("What", "the", "crap"); //Say the thingy
    }

    @Override
    public void loop() {

    }

}
