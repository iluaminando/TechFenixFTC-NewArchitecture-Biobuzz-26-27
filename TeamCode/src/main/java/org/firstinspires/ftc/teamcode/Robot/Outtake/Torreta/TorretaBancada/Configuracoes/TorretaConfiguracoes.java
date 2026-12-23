package org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta.TorretaBancada.Configuracoes;
import com.qualcomm.robotcore.hardware.DcMotorEx;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

@Data
@Builder
@AllArgsConstructor
public class TorretaConfiguracoes {
    private String configuracaoId;
    private String motor;
    private int dentes_engrenagem_motor;
    private int dentes_engrenagem_torreta;
    private int dentes_engrenagem_throughBore;
    private double relacao_torreta_throughBore;
    private double relacao_torreta_motor;
    private double relacao_throughBore_motor;
    private double ticks_per_rev;
    private double ticks_per_sec;
    private DcMotorEx encoder;

    private double getRelacaoDeEngrenagem(int maiorEngrenagem, int menorEngrenagem) {
        return maiorEngrenagem / menorEngrenagem;
    }
    private double toRPM(double ticksPerSec, double relacaoEngrenagem) {
        double encoderRPM = (ticksPerSec / ticks_per_rev) * 60;
        return  encoderRPM * relacaoEngrenagem;
    }
    private double toDegrees(double ticksPerSec, double relacaoEngrenagem) {
        return toRPM(ticksPerSec, relacaoEngrenagem) * 6;
    }

    public double getVelocity(VelocityUnit unit) {
        double ticksPerSec = encoder.getVelocity();
        switch (unit) {
            case RPM:
                return toRPM(ticksPerSec, relacao_torreta_throughBore);

            case TICKS_PER_SEC:
                return ticksPerSec;

            case DEGREES_PER_SEC:
                return toDegrees(ticksPerSec, relacao_torreta_throughBore);

            default:
                throw new IllegalArgumentException("Unidade Inválida");

        }
    }
    // nao sei se curto essa forma de passar as relacoes e pegar a velocidade, mas n sei como melhorar
    public double getVelocity(VelocityUnit unit, double relacaoEngrenagem) {
        double ticksPerSec = encoder.getVelocity();
        switch (unit) {
            case RPM:
                return toRPM(ticksPerSec, relacaoEngrenagem);

            case TICKS_PER_SEC:
                return ticksPerSec;

            case DEGREES_PER_SEC:
                return toDegrees(ticksPerSec,relacaoEngrenagem);

            default:
                throw new IllegalArgumentException("Unidade Inválida");

        }
    }
}
