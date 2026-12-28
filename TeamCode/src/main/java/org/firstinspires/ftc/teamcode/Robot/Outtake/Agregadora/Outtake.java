package org.firstinspires.ftc.teamcode.Robot.Outtake.Agregadora;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.commands.Commands.waitUntil;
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
       fsmOuttake.put(EstadosOuttake.LANCAMENTO_CURTO, lancamento(EstadosShooter.LACAMENTO_CURTO));
       fsmOuttake.put(EstadosOuttake.LANCAMENTO_MEDIO, lancamento(EstadosShooter.LANCAMENTO_MEDIO));
       fsmOuttake.put(EstadosOuttake.LANCAMENTO_LONGO, lancamento(EstadosShooter.LANCAMENTO_LONGO));
       fsmOuttake.put(EstadosOuttake.STOPPED, stopped());
    }
    private Command lancamento(EstadosShooter estado) {
        return sequential(
                instant(() -> shooter.setEstadosShooter(estado)),

                waitUntil(() ->
                        shooter.getEstadosShooter() != estado || shooterPronto()
                ),

                instant(() -> {
                    if (shooter.getEstadosShooter() == estado && shooterPronto()) {
                        trava.setEstadosTrava(EstadosTrava.ABERTA);
                    }
                })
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
    public void mudarEstadoTrava() {
        switch (trava.getEstadosTrava()) {
            case ABERTA:
                trava.setEstadosTrava(EstadosTrava.FECHADA);
                break;
            case FECHADA:
                trava.setEstadosTrava(EstadosTrava.ABERTA);
                break;
        }
    }
    public void mudarEstadoTorreta() {
        switch (torreta.getEstadosTorreta()) {
            case AUTOMATICO:
                torreta.setEstadosTorreta(EstadosTorreta.FIXO);
                break;
            case FIXO:
                torreta.setEstadosTorreta(EstadosTorreta.AUTOMATICO);
                break;
        }
    }
    @SuppressWarnings("unused")
    public void abrirTrava() {
        trava.setEstadosTrava(EstadosTrava.ABERTA);
    }
    public void fecharTrava() {
        trava.setEstadosTrava(EstadosTrava.FECHADA);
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
