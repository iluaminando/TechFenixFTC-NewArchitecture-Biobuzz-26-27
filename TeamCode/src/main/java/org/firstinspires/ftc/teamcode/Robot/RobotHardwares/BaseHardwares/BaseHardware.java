package org.firstinspires.ftc.teamcode.Robot.RobotHardwares.BaseHardwares;

import com.qualcomm.hardware.limelightvision.Limelight3A;
import com.qualcomm.robotcore.hardware.DcMotorEx;
import com.qualcomm.robotcore.hardware.HardwareDevice;
import com.qualcomm.robotcore.hardware.I2cDevice;
import com.qualcomm.robotcore.hardware.Servo;

import org.firstinspires.ftc.teamcode.Robot.RobotHardwares.HardwareDeviceSpec.ConnectStatus;
import org.firstinspires.ftc.teamcode.Robot.RobotHardwares.HardwareDeviceSpec.HardwareDevicesSpec;
import org.firstinspires.ftc.teamcode.Robot.RobotHardwares.HardwareDeviceSpec.Hub;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class BaseHardware {
        public static HardwareDevicesSpec<DcMotorEx> motor0c =
                HardwareDevicesSpec.<DcMotorEx>builder()
                        .hub(Hub.CONTROL_HUB)
                        .id("motor.0c")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(0)
                        .usualName("motor na porta 0 do control")
                        .deviceType(DcMotorEx.class)
                        .configName("motor0c")
                        .build();
        public static HardwareDevicesSpec<DcMotorEx> motor1c =
                HardwareDevicesSpec.<DcMotorEx>builder()
                        .hub(Hub.CONTROL_HUB)
                        .id("motor.1c")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(1)
                        .usualName("motor na porta 1 do control")
                        .deviceType(DcMotorEx.class)
                        .configName("motor1c")
                        .build();
        public static HardwareDevicesSpec<DcMotorEx> motor2c =
                HardwareDevicesSpec.<DcMotorEx>builder()
                        .hub(Hub.CONTROL_HUB)
                        .id("motor.2c")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(2)
                        .usualName("motor na porta 2 do control")
                        .deviceType(DcMotorEx.class)
                        .configName("motor2c")
                        .build();
        public static HardwareDevicesSpec<DcMotorEx> motor3c =
                HardwareDevicesSpec.<DcMotorEx>builder()
                        .hub(Hub.CONTROL_HUB)
                        .id("motor.3c")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(3)
                        .usualName("motor na porta 3 do control")
                        .deviceType(DcMotorEx.class)
                        .configName("motor3c")
                        .build();

        //TODO                  MOTORES EXPANSION
        public static HardwareDevicesSpec<DcMotorEx> motor0e =
                HardwareDevicesSpec.<DcMotorEx>builder()
                        .hub(Hub.EXPANSION_HUB)
                        .id("motor.0e")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(0)
                        .usualName("motor na porta 0 do expansion")
                        .deviceType(DcMotorEx.class)
                        .configName("motor0e")
                        .build();
        public static HardwareDevicesSpec<DcMotorEx> motor1e =
                HardwareDevicesSpec.<DcMotorEx>builder()
                        .hub(Hub.EXPANSION_HUB)
                        .id("motor.1e")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(1)
                        .usualName("motor na porta 1 do expansion")
                        .deviceType(DcMotorEx.class)
                        .configName("motor1e")
                        .build();
        public static HardwareDevicesSpec<DcMotorEx> motor2e =
                HardwareDevicesSpec.<DcMotorEx>builder()
                        .hub(Hub.EXPANSION_HUB)
                        .id("motor.2e")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(2)
                        .usualName("motor na porta 2 do expansion")
                        .deviceType(DcMotorEx.class)
                        .configName("motor2e")
                        .build();
        public static HardwareDevicesSpec<DcMotorEx> motor3e =
                HardwareDevicesSpec.<DcMotorEx>builder()
                        .hub(Hub.EXPANSION_HUB)
                        .id("motor.3e")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(3)
                        .usualName("motor na porta 3 do expansion")
                        .deviceType(DcMotorEx.class)
                        .configName("motor3e")
                        .build();
        //               SERVOS CONTROL
        public static HardwareDevicesSpec<Servo> servo0c =
                HardwareDevicesSpec.<Servo>builder()
                        .hub(Hub.CONTROL_HUB)
                        .id("servo.0c")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(0)
                        .usualName("servo na porta 0 do control")
                        .deviceType(Servo.class)
                        .configName("porta0c")
                        .build();
        public static HardwareDevicesSpec<Servo> servo1c =
                HardwareDevicesSpec.<Servo>builder()
                        .hub(Hub.CONTROL_HUB)
                        .id("servo.1c")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(1)
                        .usualName("servo na porta 1 do control")
                        .deviceType(Servo.class)
                        .configName("porta1c")
                        .build();
        public static HardwareDevicesSpec<Servo> servo2c =
                HardwareDevicesSpec.<Servo>builder()
                        .hub(Hub.CONTROL_HUB)
                        .id("servo.2c")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(2)
                        .usualName("servo na porta 2 do control")
                        .deviceType(Servo.class)
                        .configName("porta2c")
                        .build();
        public static HardwareDevicesSpec<Servo> servo3c =
                HardwareDevicesSpec.<Servo>builder()
                        .hub(Hub.CONTROL_HUB)
                        .id("servo.3c")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(3)
                        .usualName("servo na porta 3 do control")
                        .deviceType(Servo.class)
                        .configName("porta3c")
                        .build();
        public static HardwareDevicesSpec<Servo> servo4c =
                HardwareDevicesSpec.<Servo>builder()
                        .hub(Hub.CONTROL_HUB)
                        .id("servo.4c")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(4)
                        .usualName("servo na porta 4 do control")
                        .deviceType(Servo.class)
                        .configName("porta4c")
                        .build();
        public static HardwareDevicesSpec<Servo> servo5c =
                HardwareDevicesSpec.<Servo>builder()
                        .hub(Hub.CONTROL_HUB)
                        .id("servo.5c")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(5)
                        .usualName("servo na porta 5 do control")
                        .deviceType(Servo.class)
                        .configName("porta5c")
                        .build();

        //                   SERVOS NO EXPANSION

        public static HardwareDevicesSpec<Servo> servo0e =
                HardwareDevicesSpec.<Servo>builder()
                        .hub(Hub.EXPANSION_HUB)
                        .id("servo.0e")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(0)
                        .usualName("servo na porta 0 do expansion hub")
                        .deviceType(Servo.class)
                        .configName("porta0e")
                        .build();
        public static HardwareDevicesSpec<Servo> servo1e =
                HardwareDevicesSpec.<Servo>builder()
                        .hub(Hub.EXPANSION_HUB)
                        .id("servo.1e")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(1)
                        .usualName("servo na porta 1 do expansion hub")
                        .deviceType(Servo.class)
                        .configName("porta1e")
                        .build();
        public static HardwareDevicesSpec<Servo> servo2e =
                HardwareDevicesSpec.<Servo>builder()
                        .hub(Hub.EXPANSION_HUB)
                        .id("servo.2e")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(2)
                        .usualName("servo na porta 2 do expansion hub")
                        .deviceType(Servo.class)
                        .configName("porta2e")
                        .build();

        public static HardwareDevicesSpec<Servo> servo3e =
                HardwareDevicesSpec.<Servo>builder()
                        .hub(Hub.EXPANSION_HUB)
                        .id("servo.3e")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(3)
                        .usualName("servo na porta 3 do expansion hub")
                        .deviceType(Servo.class)
                        .configName("porta3e")
                        .build();

        public static HardwareDevicesSpec<Servo> servo4e =
                HardwareDevicesSpec.<Servo>builder()
                        .hub(Hub.EXPANSION_HUB)
                        .id("servo.4e")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(4)
                        .usualName("servo na porta 4 do expansion hub")
                        .deviceType(Servo.class)
                        .configName("porta4e")
                        .build();

        public static HardwareDevicesSpec<Servo> servo5e =
                HardwareDevicesSpec.<Servo>builder()
                        .hub(Hub.EXPANSION_HUB)
                        .id("servo.5e")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(5)
                        .usualName("servo na porta 5 do expansion hub")
                        .deviceType(Servo.class)
                        .configName("porta5e")
                        .build();

        //               SERVOS NO SERVO HUB
        public static HardwareDevicesSpec<Servo> servo0s =
                HardwareDevicesSpec.<Servo>builder()
                        .hub(Hub.SERVO_HUB)
                        .id("servo.0s")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(0)
                        .usualName("servo na porta 0 do servo hub")
                        .deviceType(Servo.class)
                        .configName("porta0s")
                        .build();
        public static HardwareDevicesSpec<Servo> servo1s =
                HardwareDevicesSpec.<Servo>builder()
                        .hub(Hub.SERVO_HUB)
                        .id("servo.1s")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(1)
                        .usualName("servo na porta 1 do servo hub")
                        .deviceType(Servo.class)
                        .configName("porta1s")
                        .build();
        public static HardwareDevicesSpec<Servo> servo2s =
                HardwareDevicesSpec.<Servo>builder()
                        .hub(Hub.SERVO_HUB)
                        .id("servo.2s")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(2)
                        .usualName("servo na porta 2 do servo hub")
                        .deviceType(Servo.class)
                        .configName("porta2s")
                        .build();

        public static HardwareDevicesSpec<Servo> servo3s =
                HardwareDevicesSpec.<Servo>builder()
                        .hub(Hub.SERVO_HUB)
                        .id("servo.3s")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(3)
                        .usualName("servo na porta 3 do servo hub")
                        .deviceType(Servo.class)
                        .configName("porta3s")
                        .build();

        public static HardwareDevicesSpec<Servo> servo4s =
                HardwareDevicesSpec.<Servo>builder()
                        .hub(Hub.SERVO_HUB)
                        .id("servo.4s")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(4)
                        .usualName("servo na porta 4 do servo hub")
                        .deviceType(Servo.class)
                        .configName("porta4s")
                        .build();

        public static HardwareDevicesSpec<Servo> servo5s =
                HardwareDevicesSpec.<Servo>builder()
                        .hub(Hub.SERVO_HUB)
                        .id("servo.5s")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(5)
                        .usualName("servo na porta 5 do servo hub")
                        .deviceType(Servo.class)
                        .configName("porta5s")
                        .build();

        //                    SENSORES CONTROL HUB
        public static HardwareDevicesSpec<Limelight3A> limelight3A =
                HardwareDevicesSpec.<Limelight3A>builder()
                        .hub(Hub.CONTROL_HUB)
                        .id("limelight3A")
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .usualName("limelight")
                        .deviceType(Limelight3A.class)
                        .configName("limelight")
                        .build();

        public static HardwareDevicesSpec<I2cDevice> sensor0c =
                HardwareDevicesSpec.<I2cDevice>builder()
                        .hub(Hub.CONTROL_HUB)
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(0)
                        .usualName("sensor na porta 0 do control hub")
                        .deviceType(I2cDevice.class)
                        .configName("i2c0c")
                        .build();
        public static HardwareDevicesSpec<I2cDevice> sensor1c =
                HardwareDevicesSpec.<I2cDevice>builder()
                        .hub(Hub.CONTROL_HUB)
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(1)
                        .usualName("sensor na porta 1 do control hub")
                        .deviceType(I2cDevice.class)
                        .configName("i2c1c")
                        .build();
        public static HardwareDevicesSpec<I2cDevice> sensor2c =
                HardwareDevicesSpec.<I2cDevice>builder()
                        .hub(Hub.CONTROL_HUB)
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(2)
                        .usualName("sensor na porta 2 do control hub")
                        .deviceType(I2cDevice.class)
                        .configName("i2c2c")
                        .build();
        public static HardwareDevicesSpec<I2cDevice> sensor3c =
                HardwareDevicesSpec.<I2cDevice>builder()
                        .hub(Hub.CONTROL_HUB)
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(3)
                        .usualName("sensor na porta 3 do control hub")
                        .deviceType(I2cDevice.class)
                        .configName("i2c3c")
                        .build();

        //                 SENSORES EXPANSION HUB

        public static HardwareDevicesSpec<I2cDevice> sensor0e =
                HardwareDevicesSpec.<I2cDevice>builder()
                        .hub(Hub.EXPANSION_HUB)
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(0)
                        .usualName("sensor na porta 0 do expansion hub")
                        .deviceType(I2cDevice.class)
                        .configName("i2c0e")
                        .build();
        public static HardwareDevicesSpec<I2cDevice> sensor1e =
                HardwareDevicesSpec.<I2cDevice>builder()
                        .hub(Hub.EXPANSION_HUB)
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(1)
                        .usualName("sensor na porta 1 do expansion hub")
                        .deviceType(I2cDevice.class)
                        .configName("i2c1e")
                        .build();
        public static HardwareDevicesSpec<I2cDevice> sensor2e =
                HardwareDevicesSpec.<I2cDevice>builder()
                        .hub(Hub.EXPANSION_HUB)
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(2)
                        .usualName("sensor na porta 2 do expansion hub")
                        .deviceType(I2cDevice.class)
                        .configName("i2c2e")
                        .build();
        public static HardwareDevicesSpec<I2cDevice> sensor3e =
                HardwareDevicesSpec.<I2cDevice>builder()
                        .hub(Hub.EXPANSION_HUB)
                        .connectStatus(ConnectStatus.NO_IDENTIFIED)
                        .porta(3)
                        .usualName("sensor na porta 3 do expansion hub")
                        .deviceType(I2cDevice.class)
                        .configName("i2c3e")
                        .build();

        public static final List<HardwareDevicesSpec<?>> ALL =
                Collections.unmodifiableList(
                        Arrays.<HardwareDevicesSpec<?>>asList(
                                motor0c,
                                motor1c,
                                motor2c,
                                motor3c,
                                motor0e,
                                motor1e,
                                motor2e,
                                motor3e,
                                servo0c,
                                servo1c,
                                servo2c,
                                servo3c,
                                servo4c,
                                servo5c,
                                servo0e,
                                servo1e,
                                servo2e,
                                servo3e,
                                servo4e,
                                servo5e,
                                servo0s,
                                servo1s,
                                servo2s,
                                servo3s,
                                servo4s,
                                servo5s
                        )
                );
        public static <T extends HardwareDevice> HardwareDevicesSpec<T>[] getDevicesByHub(Hub hub) {
            List<HardwareDevicesSpec<T>> HubDevices = new ArrayList<>();
            for (HardwareDevicesSpec<?> spec : BaseHardware.ALL) {
                if (spec.getHub() == hub) {
                    HubDevices.add((HardwareDevicesSpec<T>) spec);
                }
            }
            return HubDevices.toArray(new HardwareDevicesSpec[0]);
        }

        public static <T extends HardwareDevice> HardwareDevicesSpec<T>[] getDevicesByType(Class<T> deviceType) {
            List<HardwareDevicesSpec<T>> TypeDevices = new ArrayList<>();
            for (HardwareDevicesSpec<?> spec : BaseHardware.ALL) {
                if(spec.getDeviceType() == deviceType) {
                    TypeDevices.add((HardwareDevicesSpec<T>) spec);
                }
            }
            return TypeDevices.toArray(new HardwareDevicesSpec[0]);
        }
        public static <T extends HardwareDevice> HardwareDevicesSpec<T>[] getDevicesByHubANDDevice(Hub hub, Class<T> objType) {
            List<HardwareDevicesSpec<T>> SpecDevice = new ArrayList<>();
            for (HardwareDevicesSpec<?> spec : BaseHardware.getDevicesByType(objType)) {
                if (spec.getHub() == hub) {
                    SpecDevice.add((HardwareDevicesSpec<T>) spec);
                }
            }
            return SpecDevice.toArray(new HardwareDevicesSpec[0]);
        }
}
