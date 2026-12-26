package org.firstinspires.ftc.teamcode.Robot.Outtake.Agregadora;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Shooter.EstadosShooter;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Shooter.Shooter;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta.EstadosTorreta;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta.Torreta;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Trava.EstadosTrava;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Trava.Trava;

import java.util.HashMap;

import lombok.Getter;
import lombok.Setter;

public class Outtake {
    private final Shooter shooter;
    private final Trava trava;
    private final Torreta torreta;
    @Setter
    @Getter
    private EstadosOuttake estadosOuttake;
    private EstadosOuttake lastState;
    private final HashMap<EstadosOuttake, Command> fsmOuttake = new HashMap<>();

    public Outtake(HardwareMap hardwareMap, ElapsedTime time) {
        shooter = new Shooter(hardwareMap, time);
        trava = new Trava(hardwareMap);
        torreta = new Torreta(hardwareMap, time);
        gerenciarOuttake();
    }
    private void gerenciarOuttake() {
       fsmOuttake.put(EstadosOuttake.LANCAMENTO_CURTO, lancamentoCurto());
       fsmOuttake.put(EstadosOuttake.LANCAMENTO_MEDIO, lancamentoMedio());
       fsmOuttake.put(EstadosOuttake.LANCAMENTO_LONGO, lancamentoLongo());
       fsmOuttake.put(EstadosOuttake.AUTOMATICO, automatico());
       fsmOuttake.put(EstadosOuttake.FIXO, fixo());
       fsmOuttake.put(EstadosOuttake.ABERTO, aberto());
       fsmOuttake.put(EstadosOuttake.FECHADO, fechado());
       fsmOuttake.put(EstadosOuttake.STOPPED, stopped());
    }
    private Command lancamentoCurto() {
        return sequential(
                instant(() -> {
                    shooter.setEstadosShooter(EstadosShooter.LACAMENTO_CURTO);
                    if(shooterPronto()) {
                        trava.setEstadosTrava(EstadosTrava.ABERTA);
                    }
        })
        );
    }
    private Command lancamentoMedio() {
        return sequential(
                instant(() -> {
                    shooter.setEstadosShooter(EstadosShooter.LANCAMENTO_MEDIO);
                    if(shooterPronto()) {
                        trava.setEstadosTrava(EstadosTrava.ABERTA);
                    }
                })
        );
    }
    private Command lancamentoLongo() {
        return sequential(
                instant(() -> {
                    shooter.setEstadosShooter(EstadosShooter.LANCAMENTO_LONGO);
                    if(shooterPronto()) {
                        trava.setEstadosTrava(EstadosTrava.ABERTA);
                    }
                })
        );
    }
    private Command aberto() {
        return sequential(
                instant(() -> trava.setEstadosTrava(EstadosTrava.ABERTA))
        );
    }
    private Command fechado() {
        return sequential(
                instant(() -> trava.setEstadosTrava(EstadosTrava.FECHADA))
        );
    }
    private Command automatico() {
        return sequential(
                instant(() -> torreta.setEstadosTorreta(EstadosTorreta.AUTOMATICO))
        );
    }
    private Command fixo() {
        return sequential(
                instant(() -> torreta.setEstadosTorreta(EstadosTorreta.FIXO))
        );
    }
    private Command stopped() {
        return sequential(
                instant(() -> {
                    trava.setEstadosTrava(EstadosTrava.FECHADA);
                    shooter.setEstadosShooter(EstadosShooter.STOPPED);
                })
        );
    }
    private void atualizarOuttake() {
        if(estadosOuttake == null || lastState == estadosOuttake) {
            return;
        }
        Command acao = fsmOuttake.get(estadosOuttake);

        if(acao != null) {
            acao.schedule();
        }
        lastState = estadosOuttake;
    }
    public void run(double robotAngle, double angAlvo, double batteryVoltage){
        atualizarOuttake();
        torreta.run(robotAngle, angAlvo);
        shooter.run(batteryVoltage);
        trava.run();
    }
    public void shooterTelemetry(Telemetry telemetry) {
       shooter.shooterTelemetryFeedback(telemetry);
    }
    public void shooterTelemetry(TelemetryManager telemetry) {
        shooter.shooterTelemetryFeedback(telemetry);
    }
    public void torretaTelemetry(Telemetry telemetry) {
        torreta.TelemetryFeedBack(telemetry);
    }
    public void torretaTelemetry(TelemetryManager telemetry) {
        torreta.TelemetryFeedBack(telemetry);
    }
    public void travaTelemetry(Telemetry telemetry) {
        trava.telemetryFeedBack(telemetry);
    }
    public void travaTelemetry(TelemetryManager telemetry) {
        trava.telemetryFeedBack(telemetry);
    }
    public boolean shooterPronto() {
        return shooter.atingiuVelocidade();
    }

}
