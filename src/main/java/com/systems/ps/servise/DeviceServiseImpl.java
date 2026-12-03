package com.systems.ps.servise;

import com.systems.ps.enums.DeviceStatus;
import com.systems.ps.repositpories.DeviceRepo;
import com.systems.ps.abstracts.DeviceServise;
import com.systems.ps.dto.device.DeviceCreate;
import com.systems.ps.dto.device.DeviceUpdate;
import com.systems.ps.entities.Device;
import com.systems.ps.shared.error.CustomResponseException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class DeviceServiseImpl implements DeviceServise {

    @Autowired
    private DeviceRepo deviceRepo;

    @Override
    public List<Device> getAllDevices() {
        return deviceRepo.findAll();
    }

    @Override
    public Device getOneDevice(UUID deviceId) {
        Device device = deviceRepo.findById(deviceId).orElseThrow(
                () -> CustomResponseException.ResourceNotFound(
                        "device with id " + deviceId + " not found"
                ));
        return device;
    }

    @Override
    public Device CreateDevice(DeviceCreate deviceCreate) {
        Device device = new Device();
        device.setName(deviceCreate.name());
        device.setType(deviceCreate.type());
        device.setSinglePrice(deviceCreate.singlePrice());
        device.setMultiPrice(deviceCreate.multiPrice());
        device.setStatus(DeviceStatus.AVAILABLE);
        deviceRepo.save(device);
        return device;
    }

    @Override
    public Device UpdateDevice(DeviceUpdate device, UUID deviceId) {

        Device devUpdate = deviceRepo.findById(deviceId)
                .orElseThrow(() -> CustomResponseException
                        .ResourceNotFound("device with id " + deviceId + " not found"));

        devUpdate.setName(device.name());
        devUpdate.setStatus(device.status());
        devUpdate.setSinglePrice(device.singlePrice());
        devUpdate.setMultiPrice(device.multiPrice());
        deviceRepo.save(devUpdate);
        return devUpdate;
    }

    @Override
    public String DeleteDevice(UUID deviceId) {
        Device devDelete = deviceRepo.findById(deviceId)
                .orElseThrow(() -> CustomResponseException
                        .ResourceNotFound("device with id " + deviceId + " not found"));

        deviceRepo.delete(devDelete);
        return "device is deleted";
    }
}
