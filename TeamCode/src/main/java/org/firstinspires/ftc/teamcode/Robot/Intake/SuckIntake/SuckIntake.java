package org.firstinspires.ftc.teamcode.Robot.Intake.SuckIntake;

import com.acmerobotics.dashboard.config.Config;
import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.Robot.RobotHardwares.RobotHardwares;

import java.util.HashMap;

import lombok.Getter;
import lombok.Setter;

@Configurable
@Config
public class SuckIntake {
    private final DcMotorEx suckIntake;
    @Setter
    @Getter
    private EstadosSuckIntake estadosSuckIntake;
    private EstadosSuckIntake lastState;
    public static double velSuckAuto = 1, velExpelirAuto = -1, velStopped = 0;
    private boolean controleManual;
    public static double maxPowerTransfer = 1, maxPowerIntake = 1;
    private double potenciaColeta, potenciaExpelir;
    private final HashMap<EstadosSuckIntake, Runnable> atualizarEstadosSuckIntake = new HashMap<>();
    public SuckIntake(HardwareMap hardwareMap, boolean controleManual) {
        this.controleManual = controleManual;
        suckIntake = hardwareMap.get(RobotHardwares.intake.getDeviceType(), RobotHardwares.intake.getConfigName());
        suckIntake.setDirection(DcMotorSimple.Direction.REVERSE);
        gerenciarEstados();
        estadosSuckIntake = EstadosSuckIntake.STOPPED;
        lastState = null;
    }
    private void coleta() {
        if (controleManual) {
            if (potenciaColeta > 0) {
                suckIntake.setPower(potenciaColeta * maxPowerIntake);
            } else {
                suckIntake.setPower(0);
            }
        } else {
            suckIntake.setPower(velSuckAuto);
        }
    }
    private void expelir() {
        if (controleManual) {
            if (potenciaExpelir > 0) {
                suckIntake.setPower(-potenciaExpelir);
            } else {
                suckIntake.setPower(0);
            }
        } else {
            suckIntake.setPower(velExpelirAuto);
        }
    }
    private void gerenciarEstados() {
        atualizarEstadosSuckIntake.put(EstadosSuckIntake.COLETA, this::coleta);
        atualizarEstadosSuckIntake.put(EstadosSuckIntake.EXPELIR, this::expelir);
        atualizarEstadosSuckIntake.put(EstadosSuckIntake.TRANSFER, () -> suckIntake.setPower(maxPowerTransfer));
        atualizarEstadosSuckIntake.put(EstadosSuckIntake.STOPPED, () -> suckIntake.setPower(velStopped));
    }
    private void atualizarIntake() {
        if(estadosSuckIntake == null) {
            return;
        }
        boolean estadoMudou = lastState != estadosSuckIntake;
         if( estadoMudou || estadosSuckIntake == EstadosSuckIntake.COLETA || estadosSuckIntake == EstadosSuckIntake.EXPELIR) {
             Runnable acao = atualizarEstadosSuckIntake.get(estadosSuckIntake);

             if (acao != null) {
                 acao.run();
             }
         }
         if(estadoMudou) {
             lastState = estadosSuckIntake;
         }
    }
    public void run( double potenciaColeta, double potenciaExpelir) {
        this.potenciaExpelir = potenciaExpelir;
        this.potenciaColeta = potenciaColeta;
        atualizarIntake();
    }
    public void telemetryFeedBack(Telemetry telemetry) {
        telemetry.addData("potencia", suckIntake.getPower());
        telemetry.addData("velocidade", suckIntake.getVelocity());
        telemetry.addData("corrente",suckIntake.getCurrent(CurrentUnit.AMPS));
        telemetry.addData("posição", suckIntake.getCurrentPosition());
        telemetry.addData("numero da porta", suckIntake.getPortNumber());
        telemetry.addData("porta", suckIntake.getConnectionInfo());
        telemetry.addData("Estado intake", estadosSuckIntake);
        telemetry.update();
    }
    public void telemetryFeedBack(TelemetryManager telemetry) {
        telemetry.addData("potencia", suckIntake.getPower());
        telemetry.addData("velocidade", suckIntake.getVelocity());
        telemetry.addData("corrente",suckIntake.getCurrent(CurrentUnit.AMPS));
        telemetry.addData("posição", suckIntake.getCurrentPosition());
        telemetry.addData("numero da porta", suckIntake.getPortNumber());
        telemetry.addData("porta", suckIntake.getConnectionInfo());
        telemetry.addData("Estado intake", estadosSuckIntake);
        telemetry.update();
    }

}
