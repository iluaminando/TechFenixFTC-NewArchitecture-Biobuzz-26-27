package org.firstinspires.ftc.teamcode.Robot.Movimentacao;

import com.bylazar.field.FieldManager;
import com.bylazar.field.PanelsField;
import com.bylazar.field.Style;
import com.bylazar.telemetry.TelemetryManager;
import com.pedropathing.localization.Localizer;
import com.pedropathing.math.Pose;
import com.pedropathing.revhub.localizers.PinpointLocalizer;
import com.qualcomm.robotcore.hardware.DcMotor;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareMap;
import com.qualcomm.robotcore.util.Range;

import org.firstinspires.ftc.robotcore.external.Telemetry;
import org.firstinspires.ftc.robotcore.external.navigation.CurrentUnit;
import org.firstinspires.ftc.teamcode.Robot.ControleRobot;
import org.firstinspires.ftc.teamcode.Robot.RobotHardwares.RobotHardwares;
import org.firstinspires.ftc.teamcode.pedro.Constants;

import java.util.HashMap;

import lombok.Getter;
import lombok.Setter;

public class Movimentacao {
    private final FieldManager field = PanelsField.INSTANCE.getField();
    private final Localizer localizer;
    private double drive,turn, strafe;
    private final DcMotorEx leftFront, leftRear, rightFront, rightRear;
    private double leftFrontpow, leftRearpow, rightFrontpow, rightRearpow;
    @Setter
    @Getter
    private EstadosMovimentacao estadosMovimentacao;
    private final HashMap<EstadosMovimentacao, Runnable> fsmMovimentacao = new HashMap<>();
    public Movimentacao(HardwareMap hardwareMap) {
        localizer = new PinpointLocalizer(hardwareMap, Constants.localizerConfig);
        leftFront = hardwareMap.get(RobotHardwares.leftFront.getDeviceType(), RobotHardwares.leftFront.getConfigName());
        leftRear = hardwareMap.get(RobotHardwares.leftRear.getDeviceType(), RobotHardwares.leftRear.getConfigName());
        rightFront = hardwareMap.get(RobotHardwares.rightFront.getDeviceType(), RobotHardwares.rightFront.getConfigName());
        rightRear = hardwareMap.get(RobotHardwares.rightRear.getDeviceType(), RobotHardwares.rightRear.getConfigName());

        leftFront.setDirection(DcMotor.Direction.FORWARD);
        leftRear.setDirection(DcMotor.Direction.FORWARD);
        rightFront.setDirection(DcMotor.Direction.REVERSE);
        rightRear.setDirection(DcMotor.Direction.REVERSE);

        estadosMovimentacao = EstadosMovimentacao.ROBOT_CENRIC;
        gerenciarMovimentacao();

    }
    private void gerenciarMovimentacao() {
        fsmMovimentacao.put(EstadosMovimentacao.ROBOT_CENRIC, this::robotCentric);
        fsmMovimentacao.put(EstadosMovimentacao.FIELD_CENTRIC, this::fieldCentric);
    }
    private void atualizarMovimentacao() {
        if(estadosMovimentacao == null) {
            return;
        }
        Runnable acao = fsmMovimentacao.get(estadosMovimentacao);
        if(acao != null) {
            acao.run();
        }
    }
    public void mudarEstadoMovimentacao() {
        switch (estadosMovimentacao) {
            case ROBOT_CENRIC:
                estadosMovimentacao = EstadosMovimentacao.FIELD_CENTRIC;
                break;
            case FIELD_CENTRIC:
                estadosMovimentacao = EstadosMovimentacao.ROBOT_CENRIC;
        }
    }
    private void robotCentric() {
        double frente = drive;
        double giro = turn;
        double lateral = strafe;

        leftFrontpow = Range.clip(frente + giro + lateral, -1, 1);
        leftRearpow = Range.clip(frente + giro - lateral, -1, 1);
        rightFrontpow = Range.clip(frente - giro - lateral, -1, 1);
        rightRearpow = Range.clip(frente - giro + lateral, -1, 1);

        leftFront.setPower(leftFrontpow);
        leftRear.setPower(leftRearpow);
        rightFront.setPower(rightFrontpow);
        rightRear.setPower(rightRearpow);

        localizer.update();
    }
    private void fieldCentric() {
        double robotHeading = localizer.pose().heading();

        double frente = drive;
        double giro = turn;
        double lateral = strafe;

        double rX = lateral * Math.cos(-robotHeading) - frente * Math.sin(-robotHeading);
        double rY = lateral * Math.sin(-robotHeading) + frente * Math.cos(-robotHeading);

        leftFrontpow = Range.clip(rY + rX + giro, -1, 1);
        leftRearpow = Range.clip(rY - rX + giro, -1, 1);
        rightFrontpow = Range.clip(rY - rX - giro, -1, 1);
        rightRearpow = Range.clip(rY + rX - giro, -1, 1);

        leftFront.setPower(leftFrontpow);
        leftRear.setPower(leftRearpow);
        rightFront.setPower(rightFrontpow);
        rightRear.setPower(rightRearpow);

        localizer.update();
    }
    public void resetHeading() {
        localizer.setHeading(Math.toRadians(0));
    }
    public double getHeading() {
        return localizer.pose().heading();
    }
    public void drawRobot(Pose pose) {
        desenharRobo(field, pose, 9.0);
        field.update();
    }

    private static void desenharRobo(FieldManager arena, Pose pose, double radius) {
        double x = pose.x();
        double y = pose.y();
        double heading = pose.heading();
        arena.setStyle(new Style("", "#2196F3", 1.0));
        arena.moveCursor(x, y);
        arena.circle(radius);
        arena.moveCursor(x, y);
        arena.line(
                x + radius * Math.cos(heading),
                y + radius * Math.sin(heading)
        );
    }
    public void telemetryPinpoint(Telemetry telemetry) {
        telemetry.addLine("====== PINPOINT =====");
        telemetry.addData("📍POS X (in)", localizer.pose().x());
        telemetry.addData("📍POS Y (in)", localizer.pose().y());
        telemetry.addData("🧭Heading (deg)", Math.toDegrees(localizer.pose().heading()));
        telemetry.addData("🧭Heading (rad)", localizer.pose().heading());
        telemetry.update();
    }
    public void telemetryPinpoint(TelemetryManager telemetry) {
        localizer.update();
        telemetry.addLine("====== PINPOINT =====");
        telemetry.addData("📍POS X (in)", localizer.pose().x());
        telemetry.addData("📍POS Y (in)", localizer.pose().y());
        telemetry.addData("🧭Heading (deg)", Math.toDegrees(localizer.pose().heading()));
        telemetry.addData("🧭Heading (rad)", localizer.pose().heading());
        telemetry.update();
    }
    public void drawRobot() {
        drawRobot(localizer.pose());
    }

    public void chassiTelemetryFeedback(Telemetry telemetry) {
        telemetry.addData("get heading", getHeading());
        telemetry.addData("frontal esquerdo corr", leftFront.getCurrent(CurrentUnit.AMPS));
        telemetry.addData("frontal direito corr", rightFront.getCurrent(CurrentUnit.AMPS));
        telemetry.addData("traseiro esquerdo corr", leftRear.getCurrent(CurrentUnit.AMPS));
        telemetry.addData("traseiro direito corr", rightRear.getCurrent(CurrentUnit.AMPS));
        telemetry.update();

    }
    public void chassiTelemetryFeedback(TelemetryManager telemetry) {
        telemetry.addData("frontal esquerdo corr", leftFront.getCurrent(CurrentUnit.AMPS));
        telemetry.addData("frontal direito corr", rightFront.getCurrent(CurrentUnit.AMPS));
        telemetry.addData("traseiro esquerdo corr", leftRear.getCurrent(CurrentUnit.AMPS));
        telemetry.addData("traseiro direito corr", rightRear.getCurrent(CurrentUnit.AMPS));
        //telemetry.addData("🧭 robot X", );
        telemetry.addData("get heading", getHeading());
        telemetry.update();


    }
    public void run(double drive, double strafe, double turn) {
        this.drive = drive;
        this.strafe = strafe;
        this.turn = turn;
       atualizarMovimentacao();
    }
}
