package org.firstinspires.ftc.teamcode.Robot.Intake.Flower;

import com.acmerobotics.dashboard.config.Config;
import com.bylazar.configurables.annotations.Configurable;
import com.bylazar.telemetry.TelemetryManager;
import com.qualcomm.robotcore.hardware.Gamepad;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.teamcode.Robot.RobotHardwares.RobotHardwares;

import java.util.HashMap;

import lombok.Getter;
import lombok.Setter;

@Configurable
@Config
public class Flower {
    private final Servo flower;
    public static double coletaPosition = 0, esperaPosition = 0;
    @Setter
    @Getter
    public EstadosFlower estadosFlower;
    private EstadosFlower lastState;
    private final HashMap<EstadosFlower, Runnable> atualizarEstadosFlower = new HashMap<>();
    public Flower(HardwareMap hardwareMap) {
        flower = hardwareMap.get(RobotHardwares.flower.getDeviceType(), RobotHardwares.flower.getConfigName());
        gerenciarFlower();
        estadosFlower = EstadosFlower.COLETA;
        lastState = null;

    }
    // funcao que diz oq a flower faz em cada estado
    private void gerenciarFlower() {
        atualizarEstadosFlower.put(EstadosFlower.COLETA, () -> flower.setPosition(coletaPosition));
        atualizarEstadosFlower.put(EstadosFlower.ESPERA, () -> flower.setPosition(esperaPosition));
    }

    //funcao responsavel por atualizar o estado da flower
    private void atualizarFlower() {
        if(estadosFlower == null || lastState == estadosFlower) {
            return;
        }
         Runnable acao = atualizarEstadosFlower.get(estadosFlower);
        if(acao != null) {
            acao.run();
        }
        lastState = estadosFlower;
    }

    // funcao run da flower
    public void run() {
        atualizarFlower();
    }

    // funcoes para pegar telemetria das coisas
    public void telemetryFeedBack(TelemetryManager telemetry) {
        telemetry.addData("posicao flower", flower.getPosition());
        telemetry.addData("numero da porta flower", RobotHardwares.flower.getPorta());
        telemetry.addData("estado", estadosFlower);
        telemetry.addData("LAST STATE", lastState);
        telemetry.update();
    }
    public void telemetryFeedBack(Telemetry telemetry) {
        telemetry.addData("posicao flower", flower.getPosition());
        telemetry.addData("numero da porta flower", RobotHardwares.flower.getPorta());
        telemetry.addData("estado", estadosFlower);
        telemetry.addData("LAST STATE", lastState);
        telemetry.update();
    }
}
