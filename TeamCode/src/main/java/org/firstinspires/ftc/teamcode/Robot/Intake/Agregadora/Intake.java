package org.firstinspires.ftc.teamcode.Robot.Intake.Agregadora;

import static com.pedropathing.ivy.commands.Commands.instant;
import static com.pedropathing.ivy.groups.Groups.sequential;

import com.pedropathing.ivy.Command;
import com.qualcomm.robotcore.hardware.HardwareMap;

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
    private final HashMap <EstadosIntake, Command> atualizarEstadosIntake = new HashMap<>();
    public Intake(HardwareMap hardwareMap, boolean controleManual) {
        this.controleManual = controleManual;
        suckIntake = new SuckIntake(hardwareMap, controleManual);
        flower = new Flower(hardwareMap);
        gerenciarIntake();
    }
     private void gerenciarIntake() {
        atualizarEstadosIntake.put(EstadosIntake.COLETA, coleta());
        atualizarEstadosIntake.put(EstadosIntake.COLETA_FLOWER, coleta_Flower());
        atualizarEstadosIntake.put(EstadosIntake.STOPPED, stopped());
        atualizarEstadosIntake.put(EstadosIntake.EXPELIR, expelir());
        atualizarEstadosIntake.put(EstadosIntake.ESPERA, espera());
        atualizarEstadosIntake.put(EstadosIntake.TRANSFER, transfer());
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
    private Command espera() {
        return sequential(
                instant(() -> flower.setEstadosFlower(EstadosFlower.ESPERA))
        );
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
        Command acao = atualizarEstadosIntake.get(estadosIntake);
        if(acao != null) {
            acao.schedule();
        }
        lastState = estadosIntake;
    }
    public void run(double potenciaColeta, double potenciaExpelir) {
        atualizarIntake();
        suckIntake.run(potenciaColeta, potenciaExpelir);
        flower.run();
    }
}

