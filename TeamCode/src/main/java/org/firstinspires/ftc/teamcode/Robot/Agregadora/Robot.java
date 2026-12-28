package org.firstinspires.ftc.teamcode.Robot.Agregadora;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitUntil;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Aliancas.AliancasInfo;
import org.firstinspires.ftc.teamcode.Robot.GerenciadorDeTelemetria.GerenciadorDeTelemetria;
import org.firstinspires.ftc.teamcode.Robot.Intake.Agregadora.EstadosIntake;
import org.firstinspires.ftc.teamcode.Robot.Intake.Agregadora.Intake;
import org.firstinspires.ftc.teamcode.Robot.Movimentacao.Movimentacao;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Agregadora.EstadosOuttake;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Agregadora.Outtake;

import java.util.HashMap;

import lombok.Getter;
import lombok.Setter;

public class Robot {
    private final Intake intake;
    private final Outtake outtake;
    private final Movimentacao movimentacao;
    private final GerenciadorDeTelemetria gerenciadorDeTelemetria;
    @Setter
    @Getter
    private EstadosRobot estadosRobot;
    private EstadosRobot lastState;
    private final VoltageSensor bateria;
    private final boolean controleManual;

    private final HashMap<EstadosRobot, Command> fsmRobot = new HashMap<>();
    public Robot(HardwareMap hardwareMap, boolean controleManual) {
        ElapsedTime time = new ElapsedTime();
        movimentacao = new Movimentacao(hardwareMap);
        this.controleManual = controleManual;
        intake = new Intake(hardwareMap, controleManual);
        outtake = new Outtake(hardwareMap, time);
        bateria = hardwareMap.voltageSensor.iterator().next();
        gerenciadorDeTelemetria = new GerenciadorDeTelemetria(intake, outtake, movimentacao);
        gerenciarRobot();
    }
    private void gerenciarRobot() {
        fsmRobot.put(EstadosRobot.LANCAMENTO_PERTO, lancamento(EstadosOuttake.LANCAMENTO_CURTO));
        fsmRobot.put(EstadosRobot.LANCAMENTO_MEDIO, lancamento(EstadosOuttake.LANCAMENTO_MEDIO));
        fsmRobot.put(EstadosRobot.LANCAMENTO_LONGE, lancamento(EstadosOuttake.LANCAMENTO_LONGO));
        fsmRobot.put(EstadosRobot.COLETA, coleta());
        fsmRobot.put(EstadosRobot.EXPELIR, expelir());
        fsmRobot.put(EstadosRobot.COLETA_FLOWER, coleta_flower());
        fsmRobot.put(EstadosRobot.TRANSFER, transfer());
        fsmRobot.put(EstadosRobot.STOPPED, stopped());
    }
    private Command lancamento(EstadosOuttake estadosOuttake) {
        return sequential(
                instant(() -> intake.setEstadosIntake(EstadosIntake.STOPPED)),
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
                        outtake.fecharTrava();
                        intake.setEstadosIntake(EstadosIntake.COLETA);
                    })
            );
        } else {
            return instant(() ->{
                outtake.setEstadosOuttake(outtake.getEstadosOuttake());
                intake.setEstadosIntake(EstadosIntake.COLETA);
            });
        }
    }
    private Command expelir() {
        if(!controleManual) {
            return sequential(
                    instant(() -> {
                        outtake.fecharTrava();
                        intake.setEstadosIntake(EstadosIntake.EXPELIR);
                    })
            );
        } else {
            return instant(() ->{
                outtake.setEstadosOuttake(outtake.getEstadosOuttake());
                intake.setEstadosIntake(EstadosIntake.EXPELIR);
            });
        }
    }

    private Command coleta_flower() {
        if(!controleManual) {
            return sequential(
                    instant(() -> {
                        outtake.fecharTrava();
                        intake.setEstadosIntake(EstadosIntake.COLETA_FLOWER);
                    })
            );
        } else {
            return instant(() -> intake.setEstadosIntake(EstadosIntake.COLETA_FLOWER));
        }
    }
    private Command transfer() {
        return sequential(
                instant(() -> {
                    outtake.fecharTrava();
                    intake.setEstadosIntake(EstadosIntake.TRANSFER);
                })
        );
    }
    private Command stopped() {
        if(controleManual) {
            return sequential(
                    instant(() -> outtake.setEstadosOuttake(EstadosOuttake.STOPPED)
                    )
            );
        } else {
            return sequential(
                    instant(() -> {
                        intake.setEstadosIntake(EstadosIntake.STOPPED);
                        outtake.setEstadosOuttake(EstadosOuttake.STOPPED);
                    })
            );
        }
    }
    public void solicitarMudarTrava() {
        outtake.mudarEstadoTrava();
    }
    public void solicitarMudarTorreta() {
        outtake.mudarEstadoTorreta();
    }
    public void solicitarMudarFlower() {
        intake.mudarEstadoFlower();
    }
    public void solicitarMudarMovimentacao() {
        movimentacao.mudarEstadoMovimentacao();
    }
    public void solicitarAngRobotReset() {
        movimentacao.resetHeading();
    }
    private void atualizarRobot() {
        if(estadosRobot == null || estadosRobot == lastState) {
            return;
        }
        Command acao = fsmRobot.get(estadosRobot);

        if(acao != null) {
            acao.schedule();
        }
        lastState = estadosRobot;
    }
    public void atualizarControlesIntake(double expelir, double coleta) {
        intake.atualizarControles(expelir, coleta);
    }
    public void atualizarControlesMovimentacao(double drive, double strafe, double turn) {
        movimentacao.atualizarControles(drive, strafe, turn);
    }

    public void run(TelemetryManager telemetryManager, Telemetry telemetry) {
        atualizarRobot();
        movimentacao.run();
        outtake.run(movimentacao.getHeading(), AliancasInfo.getAgleHive(), bateria.getVoltage());
        intake.run();
        gerenciadorDeTelemetria.gerenciarTelemetria(telemetry);
        gerenciadorDeTelemetria.gerenciarTelemetria(telemetryManager);
    }
}
