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

//Credit to Claude for setting up dummy constants and tuning steps
public class Constants {

    // REPLACE with the Mecanum tuner's Java block (step B2).
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set("left_Front");
        c.frontRightName.set("right_Front");
        c.backLeftName.set("left_Back");
        c.backRightName.set("right_Back");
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
        c.leftPodY.set(-9.196666363766365);
        c.rightPodY.set(9.67468894007886);
        c.strafePodX.set(-4.57886505468979);
        c.forwardTicksToInches.set(0.003484343883975378);
        c.strafeTicksToInches.set(0.0030004688232536333);
        c.turnTicksToRadians.set(0.003582350595839323);
        c.leftEncoderDirection.set(Encoder.REVERSE);
        c.rightEncoderDirection.set(Encoder.FORWARD);
        c.strafeEncoderDirection.set(Encoder.REVERSE);
    });

    // REPLACE with the Foresight tuner's Java block (step C2).
    /* public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.3385386354825321);
                Controller secondaryTranslationalForward = Controller.proportional(0.12508097989185443);
                Controller primaryTranslationalLateral = Controller.proportional(3.3582977370215588);
                Controller secondaryTranslationalLateral = Controller.proportional(1.2408012784612528);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.017865126932111206));
                c.brake.set(Controller.proportionalFeedforward(0.015185357892294525));

                c.headingFeedback.set(Controller.proportional(3.0));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.036970845199564305, 0.007280450253435209));

                c.linearBrakeCoefficients.set(Matrix.diag(0.008560383647976004, 0.02162532182449314));
                c.quadraticBrakeCoefficients.set(Matrix.diag(4.947141785580302E-5, 1.6E-4));

                c.maxAchievableForwardVelocity.set(51.34408525676114);
                c.maxAchievableStrafeVelocity.set(42.06193302883761);
                c.naturalForwardDeceleration.set(42.87157407348161);
                c.naturalStrafeDeceleration.set(125.9825373567209);
            }
    ); */

    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.7369126477735864);
                Controller secondaryTranslationalForward = Controller.proportional(0.2722695326837434);
                Controller primaryTranslationalLateral = Controller.proportional(2.332833013670256);
                Controller secondaryTranslationalLateral = Controller.proportional(0.8619194641050045);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.013896156139814328));
                c.brake.set(Controller.proportionalFeedforward(0.011811732718842179));

                c.headingFeedback.set(Controller.proportional(3.6986707767639198));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.04711930232657565, 0.00484056656868817));

                c.linearBrakeCoefficients.set(Matrix.diag(0.04482057724818371, 0.0514893392817169));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0018255347962612054, 0.0016081449428564933));

                c.maxAchievableForwardVelocity.set(74.38117683089752);
                c.maxAchievableStrafeVelocity.set(51.95661322805436);
                c.naturalForwardDeceleration.set(45.29367479683116);
                c.naturalStrafeDeceleration.set(56.54046080238441);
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
