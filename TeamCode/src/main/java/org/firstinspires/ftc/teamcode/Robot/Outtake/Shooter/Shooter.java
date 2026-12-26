package org.firstinspires.ftc.teamcode.Robot.Outtake.Shooter;

import com.acmerobotics.dashboard.config.Config;
import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Shooter.ShooterBancada.Configuracao.ConfiguracoesShooter;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Shooter.ShooterBancada.Configuracao.ShootersConfigurados;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Shooter.ShooterBancada.Monitor.MonitorShooter;
import org.firstinspires.ftc.teamcode.Robot.RobotHardwares.RobotHardwares;

import java.util.HashMap;

import lombok.Getter;
import lombok.Setter;

@Config
@Configurable
public class Shooter {
    private final DcMotorEx shooter;
    @Setter
    @Getter
    private EstadosShooter estadosShooter;
    private EstadosShooter lastState;
    private final ConfiguracoesShooter shooterConfigurado;
    private final MonitorShooter monitorShooter;
    public static double kP = 0.00070,  shooter_Ks_Volts = 0.1955907387, shooter_Kv_Volts_Por_Rpm = 0.002206715164;
    public static double margem_Perto = 50, margem_Medio = 75, margem_Longe = 0, margem_Stopped = 0;
    public static double velCurto, velMedio, velLongo, velStopped = 0;
    private double targetVel, margem;
    private final HashMap<EstadosShooter, Runnable> fsmShooter = new HashMap<>();
    public Shooter(HardwareMap hardwareMap, ElapsedTime time) {
        shooter = hardwareMap.get(RobotHardwares.shooter.getDeviceType(), RobotHardwares.shooter.getConfigName());
        shooter.setZeroPowerBehavior(DcMotor.ZeroPowerBehavior.FLOAT);
        shooter.setMode(DcMotor.RunMode.RUN_WITHOUT_ENCODER);
        estadosShooter = EstadosShooter.STOPPED;
        gerenciarShooter();
        shooterConfigurado = ShootersConfigurados.shooter_02;
        monitorShooter = new MonitorShooter(shooter, time, shooterConfigurado);
        lastState = null;
    }

    // funcao do pf do shooter
    private double pf(double batteryVoltage) {
        if (targetVel <= 0 || batteryVoltage <= 0) {
            return 0;
        }
        double feedforwardVolts = shooter_Ks_Volts + shooter_Kv_Volts_Por_Rpm * targetVel;
        double erro = targetVel - shooterConfigurado.getRPMFLywheel();
        double proporcionalPotencia = erro * kP;
        double ff = feedforwardVolts / batteryVoltage;
        return Range.clip(proporcionalPotencia + ff, -1, 1);
    }

    // funcao que define oq acontece em cada estado
    private void gerenciarShooter() {
        fsmShooter.put(EstadosShooter.LACAMENTO_CURTO, () -> setTarget_Margem(velCurto, margem_Perto));
        fsmShooter.put(EstadosShooter.LANCAMENTO_MEDIO, () -> setTarget_Margem(velMedio, margem_Medio));
        fsmShooter.put(EstadosShooter.LANCAMENTO_LONGO, () -> setTarget_Margem(velLongo, margem_Longe));
        fsmShooter.put(EstadosShooter.STOPPED, () -> setTarget_Margem(velStopped, margem_Stopped));
    }

    //funcao que atualiza o estado do shooter
    private void atualizarShooter() {
        if(estadosShooter == null || lastState == estadosShooter) {
            return;
        }
        Runnable acao = fsmShooter.get(estadosShooter);
        if(acao != null) {
            acao.run();
        }
        lastState = estadosShooter;
    }
    //funcao pra defiir margem e velocidade alvo de cada estado
     private void setTarget_Margem(double targetVel, double margem) {
        this.targetVel = targetVel;
        this.margem = margem;
     }
     //funcao que retorna qnd o shooter está pronto para lancar
     public boolean atingiuVelocidade() {
        if(estadosShooter != lastState) {
            return false;
        }
        return shooterConfigurado.getRPMFLywheel() >= targetVel - margem;
     }

     //funcao run
     public void run(double batteryVoltage) {
        shooterConfigurado.setTicksPerSec(shooter.getVelocity());
        atualizarShooter();
        shooter.setPower(pf(batteryVoltage));
     }

     // funcoes para telemetria das coisas(drive, dash e panels)
    public void shooterTelemetryFeedback(Telemetry telemetry) {
        shooterConfigurado.setTicksPerSec(shooter.getVelocity());
        monitorShooter.telemetria(telemetry);
        telemetry.addData("velocidade alvo", targetVel);
        telemetry.addData("estado shooter", estadosShooter);
        telemetry.update();
    }
    public void shooterTelemetryFeedback(TelemetryManager telemetry) {
        shooterConfigurado.setTicksPerSec(shooter.getVelocity());
        monitorShooter.telemetria(telemetry);
        telemetry.addData("velocidade alvo", targetVel);
        telemetry.addData("estado shooter", estadosShooter);
        telemetry.update();
    }
}
