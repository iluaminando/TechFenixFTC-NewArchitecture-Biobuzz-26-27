package org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta;

import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DcMotorSimple;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.ElapsedTime;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta.TorretaBancada.AngleControl.AngleControl;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta.TorretaBancada.Configuracoes.TorretaConfiguracoes;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta.TorretaBancada.Configuracoes.TorretasConfiguradas;
import org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta.TorretaBancada.Monitor.MonitorTorreta;
import org.firstinspires.ftc.teamcode.Robot.RobotHardwares.RobotHardwares;

import java.util.HashMap;

import lombok.Getter;
import lombok.Setter;

public class Torreta {
    private final DcMotorEx torreta, throughtBore;
    private final MonitorTorreta monitor;
    private final TorretaConfiguracoes torretaConfigurada;
    private double erro, p;
    public static double kP = 0.050;
    public static double angleFC = 0.0106;
    public static double fixedAngle = 90;
    private double targetAngle;
    public static double limiteHorarioGraus = 90;
    public static double limiteAntiHorarioGraus = -90;
    @Getter
    @Setter
    private EstadosTorreta estadosTorreta;
    private EstadosTorreta lastState;
    private final HashMap<EstadosTorreta, Runnable> atualizarEstadosTorreta = new HashMap<>();
    public Torreta(HardwareMap hardwareMap, ElapsedTime time) {
        torreta = hardwareMap.get(RobotHardwares.torreta.getDeviceType(), RobotHardwares.torreta.getConfigName());
        throughtBore = hardwareMap.get(RobotHardwares.throughBore.getDeviceType(), RobotHardwares.throughBore.getConfigName());
        throughtBore.setDirection(DcMotorSimple.Direction.REVERSE);
        torretaConfigurada = TorretasConfiguradas.torreta_02;
        monitor = new MonitorTorreta(torreta, throughtBore, time, torretaConfigurada);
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
    private void gerenciarTorreta() {
        atualizarEstadosTorreta.put(EstadosTorreta.AUTOMATICO, () -> setTarget());
        atualizarEstadosTorreta.put(EstadosTorreta.FIXO, () -> setTarget(fixedAngle));
    }
    public void run(double targetAngle, double robotAngle) {

    }
}
