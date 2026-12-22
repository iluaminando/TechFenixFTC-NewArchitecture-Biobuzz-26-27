package org.firstinspires.ftc.teamcode.Robot.RobotHardwares;

import com.qualcomm.hardware.gobilda.GoBildaPinpointDriver;
import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.ColorRangeSensor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.DistanceSensor;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Robot.RobotHardwares.BaseHardwares.BaseHardware;
import org.firstinspires.ftc.teamcode.Robot.RobotHardwares.HardwareDeviceSpec.HardwareDevicesSpec;

public class RobotHardwares {
    /*
     * ==========================================
     *          MAPEAMENTO DE HARDWARE
     * ==========================================
     *
     * CONTROL HUB
     *
     * Motores:
     * Motor 0 - rightFront (Tração dianteira direita)
     * Motor 1 - leftFront  (Tração dianteira esquerda)
     * Motor 2 - leftRear   (Tração traseira esquerda)
     * Motor 3 - rightRear  (Tração traseira direita)
     *
     * Servos:
     * Servo 5 - Flower
     *
     * Sensores I2C:
     * I2C 0 - sensorDireitaFunil (desligado)
     * I2C 1 - sensorFinal (desligado)
     * I2C 3 - sensorCentroTerceira
     *
     * USB:
     * Limelight 3A - limelight
     *
     *
     * EXPANSION HUB
     *
     * Motores:
     * Motor 0 - torreta
     * Motor 0 - throughBore (Encoder da torreta)
     * Motor 1 - encoder interno do motor da torreta (somente leitura)
     * Motor 2 - intake
     * Motor 3 - shooter
     *
     * Servos:
     * Servo 0 - rampaIntakeDireito
     * Servo 2 - trava do shooter
     *
     * Sensores I2C:
     * I2C 1 - sensorEsquerdaFunil (desligado)
     * Pinpoint - nome na configuracao: i2c2e (porta fisica informada: I2C 1)
     * I2C 2 - sensorTorreta (localizacao a confirmar: porta indicada como defeituosa)
     * I2C 3 - sensorCentroSegunda (desligado)
     *
     *
     * SERVO HUB
     *
     * Servo 3 - Flor esquerda
     * Servo 5 - Flor direita
     *
     * ==========================================
     *
     * OBSERVAÇÕES:
     *  - portas que nao funcionam: I2C 0 do Control Hub; I2C 0 e 2 do Expansion Hub
     * - O throughBore é o encoder da torreta.
     * - torreta e throughBore compartilham a referência
     *   do Motor 0 propositalmente.
     * - Confirmar a correspondencia entre nomes da configuracao e portas fisicas.
     *
     */

    //TODO CHASSI
    public static HardwareDevicesSpec<DcMotorEx> leftFront = BaseHardware.motor1c
            .withIdentity(
                    "chassi.left.front",
                    "motor da frente esquerdo ",
                    DcMotorEx.class
            );
    public static HardwareDevicesSpec<DcMotorEx> leftRear = BaseHardware.motor2c
            .withIdentity(
                    "chassi.left.rear",
                    "motor traseiro esquerdo",
                    DcMotorEx.class
            );
    public static HardwareDevicesSpec<DcMotorEx> rightFront = BaseHardware.motor0c
            .withIdentity(
                    "chassi.right.front",
                    "motor da frente direito chassi",
                    DcMotorEx.class
            );
    public static HardwareDevicesSpec<DcMotorEx> rightRear = BaseHardware.motor3c
            .withIdentity(
                    "chassi.right.rear",
                    "motor de trás direito do chassi",
                    DcMotorEx.class
            );

    //TODO SUBSISTEMAS
    //TODO INTAKE
    public static HardwareDevicesSpec<DcMotorEx> intake = BaseHardware.motor2e
            .withIdentity(
                    "intake.motor",
                    "motor do intake/transfer",
                    DcMotorEx.class
            );
    public static HardwareDevicesSpec<Servo> rampaIntakeDireito = BaseHardware.servo0e
            .withIdentity(
                    "intake.rampa.servo.direita",
                    "servo do lado direito da rampa do intake pra coletar na flor",
                    Servo.class
            );
    public static HardwareDevicesSpec<Servo> rampaIntakeEsquerdo = BaseHardware.servo4s
            .withIdentity(
                    "intake.rampa.servo.esquerdo",
                    "servo do lado esquerdo da rampa do intake pra coletar na flor",
                    Servo.class
            );
    public static HardwareDevicesSpec<Servo> flower = BaseHardware.servo5c
            .withIdentity(
                    "intake.flower.servo",
                    "servo do Flower",
                    Servo.class
            );
    // TODO OUTTAKE

    public static HardwareDevicesSpec<DcMotorEx> torreta = BaseHardware.motor0e
            .withIdentity(
                    "outtake.torreta.motor",
                    "motor da torreta",
                    DcMotorEx.class
            );
    public static HardwareDevicesSpec<Servo> trava = BaseHardware.servo2e
            .withIdentity(
                    "outtake.shooter.trava",
                    "trava do shooter",
                    Servo.class
            );
    public static HardwareDevicesSpec<DcMotorEx> shooter = BaseHardware.motor3e
            .withIdentity(
                    "outtake.shooter.motor",
                    "motor do shooter",
                    DcMotorEx.class

            );
    //TODO SENSORES
    //TODO OUTTAKE SENSORES
    public static HardwareDevicesSpec<DcMotorEx> throughBore = BaseHardware.motor0e
            .withIdentity(
                    "outtake.torreta.throughBore",
                    "encoder(throughBore) da torreta",
                    DcMotorEx.class
            );

    public static HardwareDevicesSpec<DcMotorEx> encoderMotorTorreta = BaseHardware.motor1e
            .withIdentity(
                    "outtake.torreta.encoder.motor",
                    "encoder interno do motor da torreta",
                    DcMotorEx.class
            );

    public static HardwareDevicesSpec<ColorRangeSensor> sensorTorreta = BaseHardware.sensor2c
            .withIdentity(
                    "outtake.torreta.sensor.color",
                    "sensor de cor da torreta",
                    ColorRangeSensor.class
            );

    // TODO SENSORES INTAKE
    public static HardwareDevicesSpec<DistanceSensor> sensorEsquerdaFunil = BaseHardware.sensor1e
            .withIdentity(
                    "transfer.sensor.distance.funil.esquerdo",
                    "sensor do funil do lado esquerdo",
                    DistanceSensor.class
            );
    public static HardwareDevicesSpec<DistanceSensor> sensorCentroSegunda = BaseHardware.sensor3e
            .withIdentity(
                    "transfer.sensor.distance.centro.direito.1",
                    "sensor do meio do transfer na segunda bola do lado direito",
                    DistanceSensor.class
            );
    public static HardwareDevicesSpec<DistanceSensor> sensorDireitaFunil = BaseHardware.sensor0c
            .withIdentity(
                    "intake.transfer.sensor.distance.funil.direito",
                    "sensor do transfer no funil do lado direito",
                    DistanceSensor.class
            );
    public static HardwareDevicesSpec<DistanceSensor> sensorCentroTerceira = BaseHardware.sensor3c
            .withIdentity(
                    "intake.transfer.sensor.distance.centro.direito.terceiraBola",
                    "sensor do meio do transfer da terceira bola do lado direito",
                    DistanceSensor.class
            );
    public static HardwareDevicesSpec<DistanceSensor> sensorFinal = BaseHardware.sensor1c
            .withIdentity(
                    "transfer.sensor.distance.final",
                    "sensor do final da rampa do transfer",
                    DistanceSensor.class
            );

    // TODO SENSORES GERAIS
    public static HardwareDevicesSpec<Limelight3A> limelight = BaseHardware.limelight3A
            .withIdentity(
                    "limelight.torreta",
                    "limelight",
                    Limelight3A.class
            );
    // TODO SENSORES CHASSI
    public static HardwareDevicesSpec<GoBildaPinpointDriver> pinpoint = BaseHardware.sensor2e
            .withIdentity(
                    "chassi.pinpoint",
                    "pinpoint",
                    GoBildaPinpointDriver.class
            );
}
