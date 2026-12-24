package org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta.TorretaBancada.Monitor;

import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.VoltageSensor;
import com.qualcomm.robotcore.util.ElapsedTime;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta.TorretaBancada.Configuracoes.TorretaConfiguracoes;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta.TorretaBancada.Configuracoes.TorretasConfiguradas;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta.TorretaBancada.Configuracoes.VelocityUnit;

public class MonitorTorreta {
    private final DcMotorEx torreta;
    private final DcMotorEx encoder;
    private final ElapsedTime timer;
    private final TorretaConfiguracoes torretaConfiguracoes;

    public MonitorTorreta(DcMotorEx torreta, DcMotorEx encoder, ElapsedTime timer, TorretaConfiguracoes torretaConfiguracoes) {
        this.encoder = encoder;
        this.torreta = torreta;
        this.timer = timer;
        this.torretaConfiguracoes = torretaConfiguracoes;
        torretaConfiguracoes.setEncoder(encoder);
    }
    public void telemetria(Telemetry telemetry) {
        telemetry.addData("torreta atual", torretaConfiguracoes.getConfiguracaoId());
        telemetry.addData("Velocidade do throughBore em ticks/s", torretaConfiguracoes.getVelocity(VelocityUnit.TICKS_PER_SEC));
        telemetry.addData("Velocidade do throughBore em RPM/s", torretaConfiguracoes.getVelocity(VelocityUnit.RPM));
        telemetry.addData("Velocidade do throughBore em Degrees/s", torretaConfiguracoes.getVelocity(VelocityUnit.DEGREES_PER_SEC));
        telemetry.addData("Velocidade da torreta em ticks/s", torretaConfiguracoes.getVelocity(VelocityUnit.TICKS_PER_SEC));
        telemetry.addData("Velocidade da torreta em RPM/s", torretaConfiguracoes.getVelocity(VelocityUnit.RPM));
        telemetry.addData("Velocidade da torreta em Degrees/s", torretaConfiguracoes.getVelocity(VelocityUnit.DEGREES_PER_SEC));
        telemetry.addData("tempo do teste", timer.seconds() + "segundos");
        telemetry.addData("corrente da torreta", torreta.getCurrent(CurrentUnit.AMPS) + "AMPS");
        telemetry.addData("potencia do motor", torreta.getPower());
        telemetry.addData("posicao do motor", torreta.getCurrentPosition() + "TICKS");
        telemetry.addData("posicao do throughBore", encoder.getCurrentPosition() + "TICKS");
        telemetry.addData("consumo de bateria", ((torreta.getCurrent(CurrentUnit.MILLIAMPS) * timer.seconds())/60)/60);
        telemetry.update();

    }
    public void telemetria(TelemetryManager telemetry) {
        telemetry.addData("torreta atual", torretaConfiguracoes.getConfiguracaoId());
        telemetry.addData("Velocidade do throughBore em ticks/s", torretaConfiguracoes.getVelocity(VelocityUnit.TICKS_PER_SEC));
        telemetry.addData("Velocidade do throughBore em RPM/s", torretaConfiguracoes.getVelocity(VelocityUnit.RPM));
        telemetry.addData("Velocidade do throughBore em Degrees/s", torretaConfiguracoes.getVelocity(VelocityUnit.DEGREES_PER_SEC));
        telemetry.addData("Velocidade da torreta em ticks/s", torretaConfiguracoes.getVelocity(VelocityUnit.TICKS_PER_SEC));
        telemetry.addData("Velocidade da torreta em RPM/s", torretaConfiguracoes.getVelocity(VelocityUnit.RPM));
        telemetry.addData("Velocidade da torreta em Degrees/s", torretaConfiguracoes.getVelocity(VelocityUnit.DEGREES_PER_SEC));
        telemetry.addData("tempo do teste", timer.seconds() + "segundos");
        telemetry.addData("corrente da torreta", torreta.getCurrent(CurrentUnit.AMPS) + "AMPS");
        telemetry.addData("potencia do motor", torreta.getPower());
        telemetry.addData("posicao do motor", torreta.getCurrentPosition() + "TICKS");
        telemetry.addData("posicao do throughBore", encoder.getCurrentPosition() + "TICKS");
        telemetry.addData("consumo de bateria", ((torreta.getCurrent(CurrentUnit.MILLIAMPS) * timer.seconds())/60)/60);

        telemetry.update();

    }
}
