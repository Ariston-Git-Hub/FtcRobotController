package org.firstinspires.ftc.teamcode;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;


@TeleOp
public class TeamCodeButPracticeThingyTHing extends OpMode {

    boolean initDone;





    @Override
    public void init() {

        telemetry.addData("Init", initDone);
        initDone = true;



    }


    @Override
    public void loop() {

        telemetry.addData("Init", initDone);

    }



}
