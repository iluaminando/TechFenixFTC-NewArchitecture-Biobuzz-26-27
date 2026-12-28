package org.firstinspires.ftc.teamcode.Aliancas;

import lombok.Getter;
import lombok.Setter;

public class AliancasInfo {
    public static double tx_VERMELHO = 59.25, ty_VERMELHO = 88.49, tx_AZUL, ty_AZUL;
    @Getter
    @Setter
    public static Aliancas alianca;
    public static double getAgleHive() {
        return Math.atan2(getTXAliance(), getTYAliance());
    }
    public static double getTXAliance() {
        if(alianca == Aliancas.AZUL) {
            return tx_AZUL;
        } else {
            return tx_VERMELHO;
        }
    }
    public static double getTYAliance() {
        if(alianca == Aliancas.AZUL) {
            return ty_AZUL;
        } else {
            return ty_VERMELHO;
        }
    }
}
