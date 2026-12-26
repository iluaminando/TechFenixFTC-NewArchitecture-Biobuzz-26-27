package org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta.TorretaBancada.AngleControl;

import com.bylazar.telemetry.TelemetryManager;

import org.firstinspires.ftc.robotcore.external.Telemetry;

import lombok.Getter;
import lombok.Setter;

public class AngleControl {
    @Setter
    @Getter
    public static double angleFC = 0.0105;
    public static double angle = 90;
    public static double angleResultado;
    public static double normAngleResult;

    public static double convertionTicksTooDregrees(double ticks, int direcao) {
        return (ticks * angleFC) * direcao;

    }
    public static double getFixedTarget(double robotAngle, double angAlvo) {
        angleResultado = angAlvo - robotAngle;
        // aqui ele garante que todos os valores a cima de 180 sejam jogados para dentro de -180 e 180
        if (angleResultado > 180) {
            normAngleResult = angleResultado - 360;
            angleResultado = normAngleResult;

        } else if (angleResultado < -180) {
            normAngleResult = angleResultado + 360;
            angleResultado = normAngleResult;
        }
        return angleResultado;
    }

    public static double getReferenceAngle(double goalTX, double goalTY, double robotTX, double robotTY) {
        angle = Math.atan2(goalTY - robotTY, goalTX - robotTX);
        return Math.toDegrees(angle);
    }

    public static void telemetryFeedBack(Telemetry telemetry){
        telemetry.addData("angle result", angleResultado);
        telemetry.addData("normalized angle", normAngleResult);
    }
    public static void telemetryFeedBack(TelemetryManager telemetry){
        telemetry.addData("angle result", angleResultado);
        telemetry.addData("normalized angle", normAngleResult);
    }
}
