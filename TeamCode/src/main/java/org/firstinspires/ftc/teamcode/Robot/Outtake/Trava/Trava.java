package org.firstinspires.ftc.teamcode.Robot.Outtake.Trava;

import com.acmerobotics.dashboard.config.Config;
import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Robot.RobotHardwares.RobotHardwares;

import java.util.HashMap;

import lombok.Getter;
import lombok.Setter;

@Configurable
@Config
public class Trava {
    private final Servo trava;
    private double openPosition = 0, closePosition = 0;
    @Setter
    @Getter
    private EstadosTrava estadosTrava;
    private EstadosTrava lastState;
    private final HashMap<EstadosTrava, Runnable> atualizarEstadosTrava = new HashMap<>();
    public Trava(HardwareMap hardwareMap) {
        trava = hardwareMap.get(RobotHardwares.trava.getDeviceType(), RobotHardwares.trava.getConfigName());
        gerenciarTrava();
        estadosTrava = EstadosTrava.FECHADA;
        lastState = null;
    }
    private void gerenciarTrava() {
        atualizarEstadosTrava.put(EstadosTrava.ABERTA, () -> trava.setPosition(openPosition));
        atualizarEstadosTrava.put(EstadosTrava.FECHADA, () -> trava.setPosition(closePosition));
    }

    //funcao responsavel por atualizar o estado da trava
    private void atualizarTrava() {
        if(estadosTrava == null || lastState == estadosTrava) {
            return;
        }
        Runnable acao = atualizarEstadosTrava.get(estadosTrava);
        if(acao != null) {
            acao.run();
        }
        lastState = estadosTrava;
    }

    // funcao run da trava
    public void run() {
        atualizarTrava();
    }

    // funcoes para pegar telemetria das coisas
    public void telemetryFeedBack(TelemetryManager telemetry) {
        telemetry.addData("posicao trava", trava.getPosition());
        telemetry.addData("numero da porta trava", RobotHardwares.trava.getPorta());
        telemetry.addData("estado", estadosTrava);
        telemetry.addData("LAST STATE", lastState);
        telemetry.update();
    }
    public void telemetryFeedBack(Telemetry telemetry) {
        telemetry.addData("posicao trava", trava.getPosition());
        telemetry.addData("numero da porta trava", RobotHardwares.trava.getPorta());
        telemetry.addData("estado", estadosTrava);
        telemetry.addData("LAST STATE", lastState);
        telemetry.update();
    }
}
