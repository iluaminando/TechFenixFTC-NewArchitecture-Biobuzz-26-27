package org.firstinspires.ftc.teamcode.pedro;

import com.pedropathing.algorithm.Foresight;
import com.pedropathing.algorithm.ForesightConfig;
import com.pedropathing.controllers.Controller;
import com.pedropathing.follower.Follower;
import com.pedropathing.math.Matrix;
import com.pedropathing.math.Vector2D;
import com.pedropathing.revhub.drivetrains.Mecanum;
import com.pedropathing.revhub.drivetrains.MecanumConfig;
import com.pedropathing.revhub.localizers.PinpointConfig;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.navigation.DistanceUnit;
import org.firstinspires.ftc.teamcode.Robot.RobotHardwares.RobotHardwares;

public class Constants {
    public static MecanumConfig drivetrainConfig = new MecanumConfig(c -> {
        c.frontLeftName.set(RobotHardwares.leftFront.getConfigName());
        c.frontRightName.set(RobotHardwares.rightFront.getConfigName());
        c.backLeftName.set(RobotHardwares.leftRear.getConfigName());
        c.backRightName.set(RobotHardwares.rightRear.getConfigName());
        c.frontLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.frontRightDirection.set(DcMotorSimple.Direction.REVERSE);
        c.backLeftDirection.set(DcMotorSimple.Direction.FORWARD);
        c.backRightDirection.set(DcMotorSimple.Direction.REVERSE);
    });
    public static PinpointConfig localizerConfig = new PinpointConfig(c -> {
        c.name.set(RobotHardwares.pinpoint.getConfigName());
        c.podType.set(GoBildaPinpointDriver.GoBildaOdometryPods.goBILDA_SWINGARM_POD);
        c.xPodOffset.set(-14.0);
        c.yPodOffset.set(-12.0);
        c.xPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.yPodDirection.set(GoBildaPinpointDriver.EncoderDirection.REVERSED);
        c.globalDistanceUnit.set(DistanceUnit.INCH);
        c.offsetUnits.set(DistanceUnit.CM);
    });
    public static ForesightConfig foresightConfig = new ForesightConfig(
            c -> {
                Controller primaryTranslationalForward = Controller.proportional(0.4786632598378973);
                Controller secondaryTranslationalForward = Controller.proportional(0.17685328439224124);
                Controller primaryTranslationalLateral = Controller.proportional(1.0741596436976926);
                Controller secondaryTranslationalLateral = Controller.proportional(0.39687328627200413);

                c.forwardTranslational.set(Controller.piecewise(secondaryTranslationalForward).put(2.5, primaryTranslationalForward));
                c.strafeTranslational.set(Controller.piecewise(secondaryTranslationalLateral).put(2.5, primaryTranslationalLateral));

                c.coast.set(Controller.proportionalFeedforward(0.0160224010273938));
                c.brake.set(Controller.proportionalFeedforward(0.01361904087328473));

                c.headingFeedback.set(Controller.proportional(7.232795436515647));
                c.headingBrakeCoefficients.set(Vector2D.cartesian(0.06394363310438761, 0.0072192192340898515));

                c.linearBrakeCoefficients.set(Matrix.diag(0.11331208068601073, 0.061902155526814474));
                c.quadraticBrakeCoefficients.set(Matrix.diag(0.0012193775388290111, 0.0018560446574565456));

                c.maxAchievableForwardVelocity.set(67.86189336087284);
                c.maxAchievableStrafeVelocity.set(52.133640170494985);
                c.naturalForwardDeceleration.set(62.728610108792374);
                c.naturalStrafeDeceleration.set(84.90702156370028);
            }
    );
    public static Follower create(HardwareMap h) {
        return new Follower(
                new PinpointLocalizer(h, localizerConfig),
                new Mecanum(h, drivetrainConfig),
                new Foresight(foresightConfig)
        );
    }
}
