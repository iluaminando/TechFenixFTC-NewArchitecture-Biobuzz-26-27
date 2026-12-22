package org.firstinspires.ftc.teamcode.Robot.Intake.SuckIntake;

import com.qualcomm.robotcore.hardware.DcMotorEx;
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
    public static double velSuckAuto = 1, velExpelirAuto = -1;
    private boolean controleManual;
    Gamepad gamepad;
    private final HashMap<EstadosSuckIntake, Runnable> atualizarEstadosSuckIntake = new HashMap<>();
    public SuckIntake(HardwareMap hardwareMap, Gamepad gamepad) {
        suckIntake = hardwareMap.get(RobotHardwares.intake.getDeviceType(), RobotHardwares.intake.getConfigName());
        this.gamepad = gamepad;
    }
    public void sugar(boolean controleManual) {
        this.controleManual = controleManual;
        if (controleManual) {
            if (gamepad.right_trigger > 0) {
                suckIntake.setPower(gamepad.right_trigger);
            } else {
                suckIntake.setPower(0);
            }
        } else if (!controleManual) {
            suckIntake.setPower(velSuckAuto);
        }
    }
        public void expelir(boolean controleManual, Gamepad gamepad) {
            this.controleManual = controleManual;
            if(controleManual) {
                if(gamepad.left_trigger > 0) {
                    suckIntake.setPower(- gamepad.left_trigger);
                } else {
                    suckIntake.setPower(0);
                }
            } else if(!controleManual) {
                suckIntake.setPower(velExpelirAuto);
            }


    private void gerenciarEstados() {
        atualizarEstadosSuckIntake.put(EstadosSuckIntake.COLETA, sugar();)
    }


}
