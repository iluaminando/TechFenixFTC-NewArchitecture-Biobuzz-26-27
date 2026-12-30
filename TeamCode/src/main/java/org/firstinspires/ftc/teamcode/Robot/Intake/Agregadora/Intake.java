package org.firstinspires.ftc.teamcode.Robot.Intake.Agregadora;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Robot.Intake.Flower.EstadosFlower;
import org.firstinspires.ftc.teamcode.Robot.Intake.Flower.Flower;
import org.firstinspires.ftc.teamcode.Robot.Intake.SuckIntake.EstadosSuckIntake;
import org.firstinspires.ftc.teamcode.Robot.Intake.SuckIntake.SuckIntake;

import java.util.HashMap;

import lombok.Getter;
import lombok.Setter;

public class Intake {
    private final SuckIntake suckIntake;
    private final Flower flower;
    private final boolean controleManual;
    @Setter
    @Getter
    private EstadosIntake estadosIntake;
    private EstadosIntake lastState;
    private final HashMap <EstadosIntake, Command> fsmIntake = new HashMap<>();
    public Intake(HardwareMap hardwareMap, boolean controleManual) {
        this.controleManual = controleManual;
        suckIntake = new SuckIntake(hardwareMap, controleManual);
        flower = new Flower(hardwareMap);
        gerenciarIntake();
    }
     private void gerenciarIntake() {
        fsmIntake.put(EstadosIntake.COLETA, coleta());
        fsmIntake.put(EstadosIntake.COLETA_FLOWER, coleta_Flower());
        fsmIntake.put(EstadosIntake.STOPPED, stopped());
        fsmIntake.put(EstadosIntake.EXPELIR, expelir());
        fsmIntake.put(EstadosIntake.TRANSFER, transfer());
     }
     private Command coleta() {
        if(controleManual) {
        return sequential(
                instant(() -> suckIntake.setEstadosSuckIntake(EstadosSuckIntake.COLETA))
        );
        } else {
            return sequential(
                    instant(() -> {
                        flower.setEstadosFlower(EstadosFlower.ESPERA);
                        suckIntake.setEstadosSuckIntake(EstadosSuckIntake.COLETA);
                    })
            );
        }
     }
     private Command coleta_Flower() {
        if(controleManual) {
            return sequential(
                    instant(() -> flower.setEstadosFlower(EstadosFlower.COLETA))
            );
        } else {
            return sequential(
               instant(() -> {
                   suckIntake.setEstadosSuckIntake(EstadosSuckIntake.COLETA);
                   flower.setEstadosFlower(EstadosFlower.COLETA);
               })
            );
        }
    }
    private Command stopped() {
        if(controleManual) {
            return sequential(
                    instant(() -> suckIntake.setEstadosSuckIntake(EstadosSuckIntake.STOPPED))
            );
        } else {
            return sequential(
                    instant(() -> {
                        suckIntake.setEstadosSuckIntake(EstadosSuckIntake.STOPPED);
                        flower.setEstadosFlower(EstadosFlower.ESPERA);})
            );
        }
    }
    private Command expelir() {
        if(controleManual) {
            return sequential(
                    instant(() -> suckIntake.setEstadosSuckIntake(EstadosSuckIntake.EXPELIR))
            );
        } else {
            return sequential(
                    instant(() -> {
                        flower.setEstadosFlower(EstadosFlower.ESPERA);
                        suckIntake.setEstadosSuckIntake(EstadosSuckIntake.EXPELIR);
                    })
            );
        }
    }
    public void mudarEstadoFlower() {
        switch (flower.getEstadosFlower()) {
            case COLETA:
                flower.setEstadosFlower(EstadosFlower.ESPERA);
                break;
            case ESPERA:
                flower.setEstadosFlower(EstadosFlower.COLETA);
                break;
        }
    }
    private Command transfer() {
        if(controleManual) {
            return sequential(
                    instant(() -> suckIntake.setEstadosSuckIntake(EstadosSuckIntake.TRANSFER))
            );
        } else {
            return sequential(
                    instant(() -> {
                        suckIntake.setEstadosSuckIntake(EstadosSuckIntake.TRANSFER);
                        flower.setEstadosFlower(EstadosFlower.ESPERA);
                    })
            );
        }
    }
    private void atualizarIntake() {
        if(estadosIntake == null || estadosIntake == lastState) {
            return;
        }
        Command acao = fsmIntake.get(estadosIntake);
        if(acao != null) {
            acao.schedule();
        }
        lastState = estadosIntake;
    }
    public void run(boolean coletaLiberada) {
        atualizarIntake();
        suckIntake.run(coletaLiberada);
        flower.run();
    }
    public void atualizarControles(double expelir, double coleta) {
        suckIntake.atualizarControles(expelir, coleta);
    }
    public void suckIntakeTelemetry(Telemetry telemetry) {
        suckIntake.telemetryFeedBack(telemetry);
    }
    public void suckIntakeTelemetry(TelemetryManager telemetry) {
        suckIntake.telemetryFeedBack(telemetry);
    }
    public void flowerTelemetry(Telemetry telemetry) {
        flower.telemetryFeedBack(telemetry);
    }
    public void flowerTelemetry(TelemetryManager telemetry) {
        flower.telemetryFeedBack(telemetry);
    }
}

