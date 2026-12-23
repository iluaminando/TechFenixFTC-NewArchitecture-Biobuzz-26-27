package org.firstinspires.ftc.teamcode.Robot.Intake.SuckIntake;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;

import org.firstinspires.ftc.teamcode.Robot.RobotHardwares.RobotHardwares;

import java.util.HashMap;

import lombok.Getter;
import lombok.Setter;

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
    }
    private void coleta(boolean controleManual, double maxPower) {
        if (controleManual) {
            if (gamepad.right_trigger > 0) {
                suckIntake.setPower(gamepad.right_trigger * maxPower);
            } else {
                suckIntake.setPower(0);
            }
        } else if (!controleManual) {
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
            } else if (!controleManual) {
                suckIntake.setPower(velExpelirAuto);
            }
        }
        private void setPower(double power) {
        suckIntake.setPower(power);
        }
    private void gerenciarEstados(boolean controleManual) {
        atualizarEstadosSuckIntake.put(EstadosSuckIntake.COLETA, () -> coleta(controleManual, maxPowerIntake));
        atualizarEstadosSuckIntake.put(EstadosSuckIntake.EXPELIR, () -> expelir(controleManual));
        atualizarEstadosSuckIntake.put(EstadosSuckIntake.TRANSFER, () -> setPower(maxPowerTransfer));
        atualizarEstadosSuckIntake.put(EstadosSuckIntake.STOPPED, () -> setPower(velStopped));
    }
    private void atualizarIntake() {
        if(estadosSuckIntake == null || lastState == estadosSuckIntake) {
            return;
        }
        Runnable acao = atualizarEstadosSuckIntake.get(estadosSuckIntake);
        if(acao != null) {
            acao.run();
        }
    }
    private void comportamentoIntake() {
        if(gamepad.right_trigger > 0 || estadosSuckIntake == EstadosSuckIntake.COLETA && lastState != EstadosSuckIntake.COLETA) {
            lastState = EstadosSuckIntake.COLETA;
        } else if (gamepad.left_trigger > 0 || estadosSuckIntake == EstadosSuckIntake.EXPELIR && lastState != EstadosSuckIntake.EXPELIR) {
            lastState = EstadosSuckIntake.EXPELIR;
        } else if (estadosSuckIntake == EstadosSuckIntake.STOPPED && lastState != EstadosSuckIntake.STOPPED) {
            lastState = EstadosSuckIntake.STOPPED;
        } else if (estadosSuckIntake == EstadosSuckIntake.TRANSFER && lastState != EstadosSuckIntake.TRANSFER) {
            lastState = EstadosSuckIntake.TRANSFER;
        }
    }


}
