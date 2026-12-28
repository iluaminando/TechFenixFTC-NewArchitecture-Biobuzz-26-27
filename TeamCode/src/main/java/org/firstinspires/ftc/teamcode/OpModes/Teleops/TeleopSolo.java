package org.firstinspires.ftc.teamcode.OpModes.Teleops;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.teamcode.Robot.Agregadora.EstadosRobot;
import org.firstinspires.ftc.teamcode.Robot.Agregadora.Robot;

@SuppressWarnings("unused")
@TeleOp(name = "teleopSolo", group = "Teleops")
public class TeleopSolo extends OpMode {
    private Robot robot;
    ElapsedTime time;
    TelemetryManager telemetryManager;

    @Override
    public void init() {
        time = new ElapsedTime();
        robot = new Robot(hardwareMap, time, true);
        telemetryManager = PanelsTelemetry.INSTANCE.getTelemetry();
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
    }

    @Override
    public void loop() {
        controlarSubsystems();
        robot.run(gamepad1.right_trigger, gamepad1.left_trigger, telemetryManager, telemetry);

    }
    private void controlarSubsystems() {
        if(gamepad1.a) {
            robot.setEstadosRobot(EstadosRobot.LANCAMENTO_PERTO);
        }
        if(gamepad1.b) {
            robot.setEstadosRobot(EstadosRobot.LANCAMENTO_MEDIO);
        }
        if(gamepad1.y) {
            robot.setEstadosRobot(EstadosRobot.LANCAMENTO_LONGE);
        }
        if(gamepad1.rightBumperWasPressed()) {
            robot.solicitarMudarTrava();
        }
        if(gamepad1.leftBumperWasPressed()) {
            robot.solicitarMudarFlower();
        }
        if(gamepad1.startWasPressed()) {
            robot.solicitarMudarTorreta();
        }
        if(gamepad1.right_trigger > 0) {
            robot.setEstadosRobot(EstadosRobot.COLETA);
        }
    }
}
