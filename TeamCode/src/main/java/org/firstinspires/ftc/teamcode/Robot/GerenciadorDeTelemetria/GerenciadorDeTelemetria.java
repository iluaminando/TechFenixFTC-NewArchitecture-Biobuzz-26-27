package org.firstinspires.ftc.teamcode.Robot.GerenciadorDeTelemetria;

import com.acmerobotics.dashboard.config.Config;
import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.TelemetryManager;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Robot.Intake.Agregadora.Intake;
import org.firstinspires.ftc.teamcode.Robot.Movimentacao.Movimentacao;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Agregadora.Outtake;

@Config
@Configurable
public class GerenciadorDeTelemetria {
    private final Intake intake;
    private final Outtake outtake;
    private final Movimentacao movimentacao;
    public static boolean
            shooter,
            torreta,
            trava,
            suckIntake,
            flower,
            outtakeTelemetry,
            intakeTelemetry,
            movimentacaoTelemetry,
            pinpoint,
            chassi,
            all,
            none;
    public GerenciadorDeTelemetria(Intake intake, Outtake outtake, Movimentacao movimentacao) {
        this.intake = intake;
        this.outtake = outtake;
        this.movimentacao = movimentacao;
    }
    public void gerenciarTelemetria(Telemetry telemetry) {
        if (!none) {
            if (shooter || outtakeTelemetry || all) {
                outtake.shooterTelemetry(telemetry);
            }
            if (torreta || outtakeTelemetry || all) {
                outtake.torretaTelemetry(telemetry);
            }
            if (trava || outtakeTelemetry || all) {
                outtake.travaTelemetry(telemetry);
            }
            if (suckIntake || intakeTelemetry || all) {
                intake.suckIntakeTelemetry(telemetry);
            }
            if (flower || intakeTelemetry || all) {
                intake.flowerTelemetry(telemetry);
            }
            if (pinpoint || movimentacaoTelemetry || all) {
                movimentacao.telemetryPinpoint(telemetry);
            }
            if (chassi || movimentacaoTelemetry || all) {
                movimentacao.chassiTelemetryFeedback(telemetry);
            }
        }
    }
    public void gerenciarTelemetria(TelemetryManager telemetry) {
        if (!none) {
            if (shooter || outtakeTelemetry || all) {
                outtake.shooterTelemetry(telemetry);
            }
            if (torreta || outtakeTelemetry || all) {
                outtake.torretaTelemetry(telemetry);
            }
            if (trava || outtakeTelemetry || all) {
                outtake.travaTelemetry(telemetry);
            }
            if (suckIntake || intakeTelemetry || all) {
                intake.suckIntakeTelemetry(telemetry);
            }
            if (flower || intakeTelemetry || all) {
                intake.flowerTelemetry(telemetry);
            }
            if (pinpoint || movimentacaoTelemetry || all) {
                movimentacao.telemetryPinpoint(telemetry);
            }
            if (chassi || movimentacaoTelemetry || all) {
                movimentacao.chassiTelemetryFeedback(telemetry);
            }
        }
    }
}
