package org.firstinspires.ftc.teamcode.OpModes.Teleops;

import com.acmerobotics.dashboard.FtcDashboard;
import com.acmerobotics.dashboard.telemetry.MultipleTelemetry;
import com.bylazar.telemetry.PanelsTelemetry;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.eventloop.opmode.OpMode;
import com.qualcomm.robotcore.eventloop.opmode.TeleOp;

import org.firstinspires.ftc.teamcode.Aliancas.Aliancas;
import org.firstinspires.ftc.teamcode.Aliancas.AliancasInfo;
import org.firstinspires.ftc.teamcode.Robot.Agregadora.Robot;
import org.firstinspires.ftc.teamcode.Robot.ControleRobot;

@SuppressWarnings("unused")
@TeleOp(name = "teleopSolo", group = "Teleops")
public class TeleopSolo extends OpMode {
    private Robot robot;
    TelemetryManager telemetryManager;
    ControleRobot controleRobot;

    @Override
    public void init() {
        AliancasInfo.setAlianca(Aliancas.VERMELHO);
        robot = new Robot(hardwareMap, true);
        telemetryManager = PanelsTelemetry.INSTANCE.getTelemetry();
        telemetry = new MultipleTelemetry(telemetry, FtcDashboard.getInstance().getTelemetry());
        controleRobot = new ControleRobot(robot);
    }

    @Override
    public void loop() {
        controleRobot.controlarSubsystems(gamepad1);
        controleRobot.controleDrive(gamepad1);
        robot.run(telemetryManager, telemetry);

    }
}
