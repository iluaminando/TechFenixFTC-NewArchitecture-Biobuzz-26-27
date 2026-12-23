package org.firstinspires.ftc.teamcode.Robot.Outtake.Shooter.ShooterBancada.Configuracao;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@AllArgsConstructor
@Builder
public class ConfiguracoesShooter {
    private String configuracaoId;
    private String modelo_Do_Motor;
    private String roda;
    private double diametro_Flywheel_Mm;
    private double relacao_Externa_Saida_Flywheel;
    private double reducao_Interna_Motor;
    private int ticks_Por_Volta_Interna;
    private double ticksPerSec;
    public double getRPMInterno() {
        return ContasShooter.rpmInterno(ticksPerSec, ticks_Por_Volta_Interna);
    }

    public double getRPMDeSaida() {
        return ContasShooter.rpmDoEixoDeSaida(getRPMInterno(), reducao_Interna_Motor);
    }
    public double getRPMFLywheel() {
        return ContasShooter.rpmFlywheel(getRPMDeSaida(), relacao_Externa_Saida_Flywheel);
    }
    public double getMeterPerSec() {
        return ContasShooter.metersPerSec(getRPMFLywheel(), diametro_Flywheel_Mm);
    }
}
