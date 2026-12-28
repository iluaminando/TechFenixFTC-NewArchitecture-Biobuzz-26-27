package org.firstinspires.ftc.teamcode.OpModes.Teleops;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Aliancas.Aliancas;
import org.firstinspires.ftc.teamcode.Aliancas.AliancasInfo;
import org.firstinspires.ftc.teamcode.Robot.Agregadora.EstadosRobot;
import org.firstinspires.ftc.teamcode.Robot.Agregadora.Robot;

@SuppressWarnings("unused")
@TeleOp(name = "teleopSolo", group = "Teleops")
public class TeleopSolo extends OpMode {
    private Robot robot;
    TelemetryManager telemetryManager;

    @Override
    public void init() {
        AliancasInfo.setAlianca(Aliancas.VERMELHO);
        robot = new Robot(hardwareMap, true);
        telemetryManager = PanelsTelemetry.INSTANCE.getTelemetry();
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
    }

    @Override
    public void loop() {
        if(gamepad1.a) {
            robot.setEstadosRobot(EstadosRobot.LANCAMENTO_PERTO);
        }
        if(gamepad1.b) {
            robot.setEstadosRobot(EstadosRobot.LANCAMENTO_MEDIO);
        }
        if(gamepad1.y) {
            robot.setEstadosRobot(EstadosRobot.LANCAMENTO_LONGE);
        }
        // controles manuais
        if(gamepad1.rightBumperWasPressed()) {
            robot.solicitarMudarTrava();
        }
        if(gamepad1.leftBumperWasPressed()) {
            robot.solicitarMudarFlower();
        }
        if(gamepad1.startWasPressed()) {
            robot.solicitarMudarTorreta();
        }
        if(gamepad1.leftStickButtonWasPressed()) {
            robot.solicitarAngRobotReset();
        }
        if(gamepad1.rightStickButtonWasPressed()) {
            robot.solicitarMudarMovimentacao();
        }

        robot.atualizarControlesIntake(expelir(), coleta());
        robot.atualizarControlesMovimentacao(gamepad1.left_stick_y, gamepad1.left_stick_x, gamepad1.right_stick_x);
        robot.run(telemetryManager, telemetry);
    }
    public double coleta() {
        if(gamepad1.right_trigger > 0) {
            robot.setEstadosRobot(EstadosRobot.COLETA);
            return gamepad1.right_trigger;
        } else {
            return 0;
        }
    }
    public double expelir() {
        if(gamepad1.left_trigger > 0) {
            robot.setEstadosRobot(EstadosRobot.EXPELIR);
            return gamepad1.left_trigger;
        } else {
            return 0;
        }
    }

}
