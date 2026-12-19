package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;


@TeleOp
public class VariableThingWithTheThingy extends OpMode {

    @Override
    public void init() {

        int teamNumber = 5627;
        double motorSpeed = 0.45;
        boolean notDead = false;
        String teamName = "Tech-Tite";
        int motorAngle = 137;


        telemetry.addData("teamNumber", teamNumber);
        telemetry.addData("motorSpeed", motorSpeed);
        telemetry.addData("notDead", notDead);
        telemetry.addData("chicken?", teamName);
        telemetry.addData("motorAngle", motorAngle);

    }


    @Override
    public void loop() {

    }
}
