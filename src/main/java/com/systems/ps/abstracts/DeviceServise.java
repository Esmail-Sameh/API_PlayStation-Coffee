package com.systems.ps.abstracts;


import com.systems.ps.dto.device.DeviceCreate;
import com.systems.ps.dto.device.DeviceUpdate;
import com.systems.ps.entities.Device;

import java.util.List;
import java.util.UUID;

public interface DeviceServise {

    public List<Device> getAllDevices();

    public Device getOneDevice(UUID deviceId);

    public Device CreateDevice(DeviceCreate device);

    public Device UpdateDevice(DeviceUpdate device, UUID deviceId);

    public String DeleteDevice(UUID deviceId);


}
