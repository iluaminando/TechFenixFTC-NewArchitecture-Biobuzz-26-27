package org.firstinspires.ftc.teamcode.Robot.Outtake.Torreta.TorretaBancada.Configuracoes;
public class TorretasConfiguradas {
    public static TorretaConfiguracoes torreta_01 = TorretaConfiguracoes.builder()
            .dentes_engrenagem_torreta(85)
            .dentes_engrenagem_motor(20)
            .dentes_engrenagem_throughBore(30)
            .relacao_torreta_throughBore(85.0/30)
            .relacao_torreta_motor(85.0/20)
            .ticks_per_rev(28)
            .configuracaoId("Torreta_01")
            .motor("motor goBilda")
            .build();
    public static TorretaConfiguracoes torreta_02 = TorretaConfiguracoes.builder()
            .dentes_engrenagem_torreta(85)
            .dentes_engrenagem_motor(16)
            .dentes_engrenagem_throughBore(16)
            .relacao_torreta_throughBore(85.0/16)
            .relacao_torreta_motor(85.0/16)
            .ticks_per_rev(28)
            .configuracaoId("Torreta_02")
            .motor("motor rev")
            .build();
}