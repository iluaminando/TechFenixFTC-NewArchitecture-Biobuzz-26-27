package org.firstinspires.ftc.teamcode.Robot.Outtake.Shooter.ShooterBancada.Monitor;

import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Shooter.ShooterBancada.Configuracao.ConfiguracoesShooter;

public class MonitorShooter {
    private final DcMotorEx shooter;
    private final ElapsedTime timer;
    private final ConfiguracoesShooter configuracoesShooter;
    public MonitorShooter(DcMotorEx shooter, ElapsedTime timer, ConfiguracoesShooter configuracoesShooter) {
        this.shooter = shooter;
        this.timer = timer;
        this.configuracoesShooter = configuracoesShooter;
    }
    public void telemetria(Telemetry telemetry) {
        telemetry.addData("shooter atual", configuracoesShooter.getConfiguracaoId());
        telemetry.addData("corrente", shooter.getCurrent(CurrentUnit.AMPS) + " AMPS");
        telemetry.addData("RPM interno do motor", configuracoesShooter.getRPMInterno() + "RPM");
        telemetry.addData("RPM do eixo de saída do motor", configuracoesShooter.getRPMDeSaida() + "RPM");
        telemetry.addData("RPM flywheel", configuracoesShooter.getRPMFLywheel() + "RPM");
        telemetry.addData("velocidade da flywheel", configuracoesShooter.getMeterPerSec() + "m/s");
        telemetry.addData("posição", shooter.getCurrentPosition() + " TICKS");
        telemetry.addData("velocidade motor", shooter.getVelocity() + "ticks/s");
        telemetry.addData("potencia shooter",shooter.getPower());
        telemetry.addData("consumo de bateria", ((shooter.getCurrent(CurrentUnit.MILLIAMPS) * timer.seconds() /60) /60));
        telemetry.update();
    }
    public void telemetria(TelemetryManager panelsTelemetry) {
        panelsTelemetry.addData("shooter atual", configuracoesShooter.getConfiguracaoId());
        panelsTelemetry.addData("corrente", shooter.getCurrent(CurrentUnit.AMPS) + " AMPS");
        panelsTelemetry.addData("RPM interno do motor", configuracoesShooter.getRPMInterno() + "RPM");
        panelsTelemetry.addData("RPM do eixo de saída do motor", configuracoesShooter.getRPMDeSaida() + "RPM");
        panelsTelemetry.addData("RPM flywheel", configuracoesShooter.getRPMFLywheel() + "RPM");
        panelsTelemetry.addData("velocidade da flywheel", configuracoesShooter.getMeterPerSec() + "m/s");
        panelsTelemetry.addData("posição", shooter.getCurrentPosition() + " TICKS");
        panelsTelemetry.addData("velocidade motor", shooter.getVelocity() + "ticks/s");
        panelsTelemetry.addData("potencia shooter",shooter.getPower());
        panelsTelemetry.addData("consumo de bateria", ((shooter.getCurrent(CurrentUnit.MILLIAMPS) * timer.seconds() /60) /60));

        panelsTelemetry.update();
    }
}
