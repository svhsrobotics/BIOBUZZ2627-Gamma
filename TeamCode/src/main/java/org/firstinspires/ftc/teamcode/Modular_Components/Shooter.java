package org.firstinspires.ftc.teamcode.Modular_Components;

import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

//The class for intake functions for the robot
public class Shooter {

    //Creates a digital reference of the motor
    DcMotorEx shooter;
    Servo pusher;

    //"init(Hardwaremap hardwaremap)" gets the hardwaremap from the Robot class and connects it to code references
    public void init(HardwareMap hardwareMap) {

        //Outline: "[device name in code] = hardwaremap.get([device type].class, [device name in config])"
        shooter = hardwareMap.get(DcMotorEx.class, "shooter_Motor");
        pusher = hardwareMap.get(Servo.class, "pusher");

        //Outline: "[device name in code].setDirecton([device type].Direction.[FORWARD/BACKWARD]"
        shooter.setDirection(DcMotor.Direction.REVERSE);
    }

    //Sets the power to a power value
    public void shoot(double speed) {
        //RPM limit is 6000, but using anything that high may delete our power

        shooter.setVelocity(speed);
    }

    public void push(boolean push) {
        if(push) {
            //Sets the servo to the furthest possible position, into the launcher
            pusher.setPosition(1.0);
        }
        else {
            //Sets the servo to the other servo extreme, near the intake
            pusher.setPosition(0.0);
        }
    }

    public double getServoPosition() {
        return pusher.getPosition();
    }

    public double getShooterVelocity(){return shooter.getVelocity();}
}
