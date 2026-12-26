package org.firstinspires.ftc.teamcode.Robot.Agregadora;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitUntil;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Robot.GerenciadorDeTelemetria.GerenciadorDeTelemetria;
import org.firstinspires.ftc.teamcode.Robot.Intake.Agregadora.EstadosIntake;
import org.firstinspires.ftc.teamcode.Robot.Intake.Agregadora.Intake;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Agregadora.EstadosOuttake;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Agregadora.Outtake;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Trava.EstadosTrava;

import java.util.HashMap;

import lombok.Getter;
import lombok.Setter;

public class Robot {
    private final Intake intake;
    private final Outtake outtake;
    private final GerenciadorDeTelemetria gerenciadorDeTelemetria;
    @Setter
    @Getter
    private EstadosRobot estadosRobot;
    private EstadosRobot lastState;
    private final boolean controleManual;
    private final HashMap<EstadosRobot, Command> fsmRobot = new HashMap<>();
    public Robot(HardwareMap hardwareMap, ElapsedTime time, boolean controleManual) {
        this.controleManual = controleManual;
        intake = new Intake(hardwareMap, controleManual);
        outtake = new Outtake(hardwareMap, time);
        gerenciadorDeTelemetria = new GerenciadorDeTelemetria(intake, outtake);
        gerenciarRobot();
    }
    private void gerenciarRobot() {
        fsmRobot.put(EstadosRobot.LANCAMENTO_PERTO, lancamento(EstadosOuttake.LANCAMENTO_CURTO));
        fsmRobot.put(EstadosRobot.LANCAMENTO_MEDIO, lancamento(EstadosOuttake.LANCAMENTO_MEDIO));
        fsmRobot.put(EstadosRobot.LANCAMENTO_LONGE, lancamento(EstadosOuttake.LANCAMENTO_LONGO));
        fsmRobot.put(EstadosRobot.COLETA, coleta());
        fsmRobot.put(EstadosRobot.COLETA_FLOWER, coleta_flower());
    }
    private Command lancamento(EstadosOuttake estadosOuttake) {
        return sequential(
                instant(() -> outtake.setEstadosOuttake(estadosOuttake)),

                waitUntil(() ->
                       outtake.getEstadosOuttake()!= estadosOuttake || outtake.shooterPronto()
                ),

                instant(() -> {
                    if (outtake.getEstadosOuttake() == estadosOuttake && outtake.shooterPronto()) {
                        intake.setEstadosIntake(EstadosIntake.COLETA);
                    } else {
                        intake.setEstadosIntake(EstadosIntake.STOPPED);
                    }
                })
        );
    }
    private Command coleta() {
        if(!controleManual) {
            return sequential(
                    instant(() -> {
                        outtake.setEstadosOuttake(EstadosOuttake.FECHADO
                        );
                        intake.setEstadosIntake(EstadosIntake.COLETA);
                    })
            );
        } else {
            return instant(() -> intake.setEstadosIntake(EstadosIntake.COLETA));
        }
    }
    private Command coleta_flower() {
        if(!controleManual) {
            return sequential(
                    instant(() -> {
                        outtake.setEstadosOuttake(EstadosOuttake.FECHADO
                        );
                        intake.setEstadosIntake(EstadosIntake.COLETA_FLOWER);
                    })
            );
        } else {
            return instant(() -> intake.setEstadosIntake(EstadosIntake.COLETA_FLOWER));
        }
    }
    private Command torreta_automatica() {
        return instant(() -> outtake.setEstadosOuttake(EstadosOuttake.AUTOMATICO));
    }
    private Command torreta_fixa() {
        return instant(() -> outtake.setEstadosOuttake(EstadosOuttake.FIXO));
    }

}
