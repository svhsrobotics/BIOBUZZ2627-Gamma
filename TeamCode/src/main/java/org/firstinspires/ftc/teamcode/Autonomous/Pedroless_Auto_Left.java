package org.firstinspires.ftc.teamcode.Autonomous;

import com.qualcomm.robotcore.eventloop.opmode.Autonomous;
import com.qualcomm.robotcore.eventloop.opmode.LinearOpMode;

import org.firstinspires.ftc.teamcode.Modular_Components.Robot;

@Autonomous
public class Pedroless_Auto_Left extends LinearOpMode {

    public Robot robot = new Robot();

    @Override
    public void runOpMode() throws InterruptedException {

        robot.init(hardwareMap, telemetry);

        robot.drive.mecanumDrive(0, -1, 0);

        sleep(1000);

        robot.drive.mecanumDrive(0, 0, 0);
    }
}
