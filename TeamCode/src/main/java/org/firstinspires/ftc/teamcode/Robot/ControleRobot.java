package org.firstinspires.ftc.teamcode.Robot;

import com.qualcomm.robotcore.hardware.Gamepad;
import org.firstinspires.ftc.teamcode.Robot.Agregadora.EstadosRobot;
import org.firstinspires.ftc.teamcode.Robot.Agregadora.Robot;

public class ControleRobot {
    private final Robot robot;
    public ControleRobot (Robot robot) {
       this.robot = robot;
    }
    public static double
            coleta,
            expelir;
    public static double
            strafe,
            turn,
            drive;
    public void controleDrive(Gamepad gamepad) {
        drive = gamepad.left_stick_y;
        turn = gamepad.right_stick_x;
        strafe = gamepad.left_stick_x;

    }
    public void controlarSubsystems(Gamepad gamepad) {
        // estados robot
        if(gamepad.a) {
            robot.setEstadosRobot(EstadosRobot.LANCAMENTO_PERTO);
        }
        if(gamepad.b) {
            robot.setEstadosRobot(EstadosRobot.LANCAMENTO_MEDIO);
        }
        if(gamepad.y) {
            robot.setEstadosRobot(EstadosRobot.LANCAMENTO_LONGE);
        }
        // controles manuais
        if(gamepad.rightBumperWasPressed()) {
            robot.solicitarMudarTrava();
        }
        if(gamepad.leftBumperWasPressed()) {
            robot.solicitarMudarFlower();
        }
        if(gamepad.startWasPressed()) {
            robot.solicitarMudarTorreta();
        }
        if(gamepad.left_stick_button) {
            robot.solicitarAngRobotReset();
        }
        if(gamepad.rightStickButtonWasPressed()) {
            robot.solicitarMudarMovimentacao();
        }
        // controle manual do intake
        if(gamepad.left_trigger > 0 ) {
            expelir = gamepad.left_trigger;
            coleta = 0;
        } else if(gamepad.right_trigger > 0) {
            coleta = gamepad.right_trigger;
            expelir = 0;
        } else {
            coleta = 0;
            expelir = 0;
        }
    }

}
