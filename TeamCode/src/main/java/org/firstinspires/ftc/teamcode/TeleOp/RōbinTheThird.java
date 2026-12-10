package org.firstinspires.ftc.teamcode.TeleOp;

import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Modular_Components.Robot;

//TeleOp class; driver controlled period
@TeleOp
public class RōbinTheThird extends OpMode {

    double intakePower = 0;
    double shooterSpeed = 0;

    //Creates a Robot object for the RōbinTheThird class
    //Outline: "public [class name] [object name] = new [class name]();"
    public Robot robot = new Robot();

    //Sends hardwaremap and telemetry abilities to other objets
    @Override
    public void init() {robot.init(hardwareMap, telemetry);}

    @Override
    public void start() {robot.shooter.push(false);}

    @Override
    public void loop() {
        //Refer control scheme for the intake control
        if(gamepad1.left_trigger > 0.1) {
            //Intake
            intakePower = 1;
        }
        else if(gamepad1.left_bumper){
            //Outtake
            intakePower = -1;
        }
        else {
            //Runs the intake on a low, default power
            intakePower = 0.1;
        }

        //Powers the intake
        robot.intake.run(intakePower);

        robot.shooter.push(gamepad1.x);

        //Shooter presets
        //USE GAMEPAD2
        if(gamepad2.dpad_left) {shooterSpeed = 2050;}
        if(gamepad2.dpad_right) {shooterSpeed = 1450;}

        //Shooter incrementation
        //Refer to control scheme
        if(gamepad1.dpadRightWasReleased()) {
            shooterSpeed += 10;
        }
        if(gamepad1.dpadUpWasReleased()) {
            shooterSpeed += 100;
        }
        if(gamepad1.dpadLeftWasReleased()) {
            shooterSpeed -= 10;
        }
        if(gamepad1.dpadDownWasReleased()) {
            shooterSpeed -= 100;
        }
        if(shooterSpeed > 6000) {shooterSpeed = 6000;}
        if(shooterSpeed < -200) {shooterSpeed = -200;}

        //Powers the shooter if the right bumper is pressed
        if (gamepad1.right_bumper){
            robot.shooter.shoot(shooterSpeed);
            telemetry.addLine("Shooter activated!");
            telemetry.addData("Target velocity:", shooterSpeed);
            telemetry.addData("Current velocity", robot.shooter.getShooterVelocity());
            if (Math.abs(robot.shooter.getShooterVelocity() - shooterSpeed) < 50) {
                telemetry.addLine("Shooter is at speed. ");
                gamepad1.rumble(20);
            }
            else {telemetry.addLine("Shooter is not at speed. ");}
        }
        else {
            //Disables the shooter if the bumper is not pressed
            robot.shooter.shoot(0);
            telemetry.addLine("Shooter not activated");
            telemetry.addData("Target velocity:", shooterSpeed);
        }

        //Calls the mecanum drive method
        robot.drive.mecanumDrive(-gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);

        //Clears telemetry and sends new ones
        telemetry.update();
    }
}
