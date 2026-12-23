package org.firstinspires.ftc.teamcode.Robot.Outtake.Shooter.ShooterBancada.Configuracao;

public class ShootersConfigurados {
    public static ConfiguracoesShooter shooter_01 =
            ConfiguracoesShooter.builder()
                    .configuracaoId("Shooter.polen.1")
                    .modelo_Do_Motor("motor rev")
                    .diametro_Flywheel_Mm(92)
                    .reducao_Interna_Motor(1)
                    .relacao_Externa_Saida_Flywheel(1)
                    .ticks_Por_Volta_Interna(28)
                    .roda("não identificado")
                    .build();
    public static  ConfiguracoesShooter shooter_02 =
            ConfiguracoesShooter.builder()
                    .configuracaoId("UnderShooter.polen.1")
                    .modelo_Do_Motor("motor rev")
                    .diametro_Flywheel_Mm(92)
                    .reducao_Interna_Motor(1)
                    .relacao_Externa_Saida_Flywheel(1)
                    .ticks_Por_Volta_Interna(28)
                    .roda("não indentificado")
                    .build();
}
