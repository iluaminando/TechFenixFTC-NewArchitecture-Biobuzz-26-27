package org.firstinspires.ftc.teamcode.Robot.Outtake.Shooter.ShooterBancada.Configuracao;

public class ContasShooter {
    public static double rpmInterno(double ticksPerSec, double ticksInternos) {
        return ticksPerSec * 60 / ticksInternos;
    }
    public static double rpmDoEixoDeSaida(double rpmInterno, double reducaoInterna) {
        return rpmInterno / reducaoInterna;
    }
    public static double rpmFlywheel(double rpmDeSaida, double relacaoSaida) {
        return rpmDeSaida / relacaoSaida;
    }
    public static double metersPerSec(double rpmFlywheel, double diametroFlywheel) {
        double pi = Math.PI;
        return rpmFlywheel * pi * (diametroFlywheel / 1000) / 60;
    }
}
