package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.Encoder;
import com.pedropathing.revhub.localizers.ThreeWheelConfig;
import com.pedropathing.revhub.localizers.ThreeWheelLocalizer;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

public class Constants {

    // REPLACE with the Mecanum tuner's Java block (step B2).
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("right_Back");
        c.frontRightName.set("left_Back");
        c.backLeftName.set("right_Front");
        c.backRightName.set("left_Front");
        c.frontLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.frontRightDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backLeftDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backRightDirection.set(DcMotorSimple.Direction.FORWARD);
    });

    // REPLACE with the Three Wheel tuner's Java block (step B3).
    public static ThreeWheelConfig localizerConfig = new ThreeWheelConfig(c -> {
        c.leftEncoderName.set("right_Back");
        c.rightEncoderName.set("right_Front");
        c.strafeEncoderName.set("left_Back");
        c.leftPodY.set(-8.039495894482087);
        c.rightPodY.set(7.458102283696566);
        c.strafePodX.set(-3.346762160848131);
        c.forwardTicksToInches.set(0.0029364982258656552);
        c.strafeTicksToInches.set(0.002974714923153198);
        c.turnTicksToRadians.set(0.0029567388689067634);
        c.leftEncoderDirection.set(Encoder.REVERSE);
        c.rightEncoderDirection.set(Encoder.FORWARD);
        c.strafeEncoderDirection.set(Encoder.REVERSE);
    });

    // REPLACE with the Foresight tuner's Java block (step C2).
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.3385386354825321);
                Controller secondaryTranslationalForward = Controller.proportional(0.12508097989185443);
                Controller primaryTranslationalLateral = Controller.proportional(3.3582977370215588);
                Controller secondaryTranslationalLateral = Controller.proportional(1.2408012784612528);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.017865126932111206));
                c.brake.set(Controller.proportionalFeedforward(0.015185357892294525));

                c.headingFeedback.set(Controller.proportional(133.180481035284));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.036970845199564305, 0.007280450253435209));

                c.linearBrakeCoefficients.set(Matrix.diag(0.008560383647976004, 0.02162532182449314));
                c.quadraticBrakeCoefficients.set(Matrix.diag(4.947141785580302E-5, -3.453026715429203E-4));

                c.maxAchievableForwardVelocity.set(51.34408525676114);
                c.maxAchievableStrafeVelocity.set(42.06193302883761);
                c.naturalForwardDeceleration.set(42.87157407348161);
                c.naturalStrafeDeceleration.set(125.9825373567209);
            }
    );

    public static Mecanum drivetrain(HardwareMap hardwareMap) {
        return new Mecanum(hardwareMap, drivetrainConfig);
    }

    public static ThreeWheelLocalizer localizer(HardwareMap hardwareMap) {
        return new ThreeWheelLocalizer(hardwareMap, localizerConfig);
    }

    // Pedro's follower = pods ("where am I?") + wheels ("how do I move?") + Foresight ("how do I stay on the path?").
    public static Follower create(HardwareMap hardwareMap) {
        return new Follower(localizer(hardwareMap), drivetrain(hardwareMap), new Foresight(foresightConfig));
    }
}
