package org.firstinspires.ftc.teamcode.Robot.Intake.SuckIntake;

import com.acmerobotics.dashboard.config.Config;
import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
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
    Gamepad gamepad;
    private final HashMap<EstadosSuckIntake, Runnable> atualizarEstadosSuckIntake = new HashMap<>();
    public SuckIntake(HardwareMap hardwareMap, Gamepad gamepad) {
        suckIntake = hardwareMap.get(RobotHardwares.intake.getDeviceType(), RobotHardwares.intake.getConfigName());
        suckIntake.setDirection(DcMotorSimple.Direction.REVERSE);
        this.gamepad = gamepad;
        estadosSuckIntake = EstadosSuckIntake.STOPPED;
        lastState = null;
        gerenciarEstados();
    }
    private void coleta(boolean controleManual, double maxPower) {
        if (controleManual) {
            if (gamepad.right_trigger > 0) {
                suckIntake.setPower(gamepad.right_trigger * maxPower);
            } else {
                suckIntake.setPower(0);
            }
        } else {
            suckIntake.setPower(velSuckAuto);
        }
    }
        private void expelir(boolean controleManual) {
            if (controleManual) {
                if (gamepad.left_trigger > 0) {
                    suckIntake.setPower(-gamepad.left_trigger);
                } else {
                    suckIntake.setPower(0);
                }
            } else {
                suckIntake.setPower(velExpelirAuto);
            }
        }
        private void setPower(double power) {
        suckIntake.setPower(power);
        }
    private void gerenciarEstados() {
        atualizarEstadosSuckIntake.put(EstadosSuckIntake.COLETA, () -> coleta(this.controleManual, maxPowerIntake));
        atualizarEstadosSuckIntake.put(EstadosSuckIntake.EXPELIR, () -> expelir(this.controleManual));
        atualizarEstadosSuckIntake.put(EstadosSuckIntake.TRANSFER, () -> setPower(maxPowerTransfer));
        atualizarEstadosSuckIntake.put(EstadosSuckIntake.STOPPED, () -> setPower(velStopped));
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
    private void comportamentoIntake() {
        if (!controleManual) {
            return;
        }
        if(gamepad.right_trigger > 0 ) {
            if(lastState != EstadosSuckIntake.COLETA) {
            estadosSuckIntake = EstadosSuckIntake.COLETA;
            }
        } else if (gamepad.left_trigger > 0) {
            if(lastState != EstadosSuckIntake.EXPELIR) {
                estadosSuckIntake = EstadosSuckIntake.EXPELIR;
            }
        } else if (lastState != EstadosSuckIntake.STOPPED) {
            estadosSuckIntake = EstadosSuckIntake.STOPPED;
        }
    }
    public void run(boolean controleManual) {
        this.controleManual = controleManual;
        atualizarIntake();
        comportamentoIntake();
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
