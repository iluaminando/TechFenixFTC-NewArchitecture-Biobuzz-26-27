package org.firstinspires.ftc.teamcode.Robot.RobotHardwares.HardwareDeviceSpec;

import com.qualcomm.robotcore.hardware.HardwareDevice;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@AllArgsConstructor
@Builder
public class HardwareDevicesSpec<T extends HardwareDevice> {
    private int porta;
    private String id;
    private String configName;
    private String usualName;
    private Class<T> deviceType;
    private Hub hub;
    @Getter(AccessLevel.NONE)
    @Setter(AccessLevel.NONE)
    private ConnectStatus connectStatus;
    private HardwareDevicesSpec<?> baseHardware;

    public ConnectStatus getConnectStatus() {
        if(baseHardware != null) {
            return baseHardware.getConnectStatus();
        }
        return connectStatus;
    }

    public void setConnectStatus(ConnectStatus connectStatus) {
        if (baseHardware != null) {
            baseHardware.setConnectStatus(connectStatus);
        } else {
            this.connectStatus = connectStatus;
        }
    }
    public <R extends HardwareDevice> HardwareDevicesSpec<R> withIdentity(
            String id,
            String usualName,
            Class<R> deviceType
    ) {
        return HardwareDevicesSpec.<R>builder()
                .porta(this.porta)
                .id(id)
                .hub(this.hub)
                .usualName(usualName)
                .configName(this.configName)
                .deviceType(deviceType)
                .baseHardware(this)
                .build();

    }

}
