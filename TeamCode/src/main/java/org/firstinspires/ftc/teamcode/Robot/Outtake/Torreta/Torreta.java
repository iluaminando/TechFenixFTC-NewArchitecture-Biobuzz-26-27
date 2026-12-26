package org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta;

import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta.TorretaBancada.AngleControl.AngleControl;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta.TorretaBancada.Configuracoes.TorretaConfiguracoes;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta.TorretaBancada.Configuracoes.TorretasConfiguradas;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta.TorretaBancada.Monitor.MonitorTorreta;
import org.firstinspires.ftc.teamcode.Robot.RobotHardwares.RobotHardwares;

import lombok.Getter;
import lombok.Setter;

public class Torreta {
    private final DcMotorEx torreta, throughtBore;
    private final MonitorTorreta monitor;
    private final TorretaConfiguracoes torretaConfigurada;
    private double erro, p, pid;
    public static double kP = 0.050;
    public static double angleFC = 0.0106;
    public static double fixedAngle = 90;
    private double targetAngle, angleAtual;
    public static double limiteHorarioGraus = 90;
    public static double limiteAntiHorarioGraus = -90;
    @Getter
    @Setter
    private EstadosTorreta estadosTorreta;
    private EstadosTorreta lastState;
    public Torreta(HardwareMap hardwareMap, ElapsedTime time) {
        torreta = hardwareMap.get(RobotHardwares.torreta.getDeviceType(), RobotHardwares.torreta.getConfigName());
        throughtBore = hardwareMap.get(RobotHardwares.throughBore.getDeviceType(), RobotHardwares.throughBore.getConfigName());
        throughtBore.setDirection(DcMotorSimple.Direction.REVERSE);
        torretaConfigurada = TorretasConfiguradas.torreta_02;
        monitor = new MonitorTorreta(torreta, throughtBore, time, torretaConfigurada);
        torretaConfigurada.setEncoder(throughtBore);
        AngleControl.setAngleFC(angleFC);
        estadosTorreta = EstadosTorreta.AUTOMATICO;
        lastState = null;
    }
    private double pid(double target, double atual) {
        erro = target - atual;
        p = erro * kP;
        return Range.clip(p, -1, 1);
    }
    private void setTarget(double targetAngle) {
        if(targetAngle > limiteHorarioGraus) {
            targetAngle = limiteHorarioGraus;
        } else if(targetAngle < limiteAntiHorarioGraus) {
            targetAngle = limiteAntiHorarioGraus;
        }
        this.targetAngle = targetAngle;
    }
    private void gerenciarTorreta(double robotAngle, double angAlvo) {
        if(estadosTorreta != lastState) {
        switch(estadosTorreta) {
            case FIXO:
                setTarget(fixedAngle);
                break;
            case STOPPED:
                torreta.setPower(0);
        }
        if(estadosTorreta == EstadosTorreta.AUTOMATICO) {
            setTarget(AngleControl.getFixedTarget(robotAngle, angAlvo));
        }
        lastState = estadosTorreta;
        }
    }
    public void run(double robotAngle, double angAlvo) {
        angleAtual = AngleControl.convertionTicksTooDregrees( throughtBore.getCurrentPosition(), 1);
        gerenciarTorreta(robotAngle, angAlvo);
        pid = pid(targetAngle,angleAtual);
        torreta.setPower(pid);
    }
    public void TelemetryFeedBack(Telemetry telemetry) {
        monitor.telemetria(telemetry);
        telemetry.addData("pid", pid);
        telemetry.addData("angleFC", AngleControl.getAngleFC());
        telemetry.addData("angulo atual", angleAtual);
        telemetry.addData("angulo alvo", targetAngle);
        telemetry.addData("kP", kP);
        telemetry.addData("p", p);
        telemetry.addData("erro", erro);
        telemetry.addData("Estado atual", estadosTorreta);
        telemetry.update();
    }

    public void TelemetryFeedBack(TelemetryManager telemetry) {
        monitor.telemetria(telemetry);
        telemetry.addData("pid", pid);
        telemetry.addData("angleFC", AngleControl.getAngleFC());
        telemetry.addData("angulo atual", angleAtual);
        telemetry.addData("angulo alvo", targetAngle);
        telemetry.addData("kP", kP);
        telemetry.addData("p", p);
        telemetry.addData("erro", erro);
        telemetry.addData("Estado atual", estadosTorreta);
        telemetry.update();
    }
}
