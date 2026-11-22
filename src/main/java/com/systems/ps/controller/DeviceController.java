package com.systems.ps.controller;

import com.systems.ps.entities.Device;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/device")
public class DeviceController {

    ArrayList<Device> devices = new ArrayList<>();

    @GetMapping
    public ArrayList<Device> getAllDevices(){
        return devices;
    }

    @GetMapping("/{deviceId}")
    public Optional<Device> getOneDevices(@PathVariable UUID deviceId){
        Optional<Device> device = devices.stream()
                .filter(dev->dev.getDeviceId().equals(deviceId)).findFirst();
        return device;
    }

    @PostMapping
    public Device CreateDevice(@RequestBody Device device){
        device.setDeviceId(UUID.randomUUID());
        devices.add(device);
        return device;
    }

    @PutMapping("/{deviceId}")
    public Optional<Device> UpdateDevice(@RequestBody Device device, @PathVariable UUID deviceId){
        Optional<Device> devUpdate = devices.stream()
                .filter(dev-> dev.getDeviceId().equals(deviceId)).findFirst();

        if(devUpdate.isPresent()){
            devUpdate.get().setName(device.getName());
            devUpdate.get().setStatus(device.getStatus());
            devUpdate.get().setHourPrice(device.getHourPrice());
            devUpdate.get().setType(device.getType());
        }
        return devUpdate;
    }

    @DeleteMapping("/{deviceId}")
    public String DeleteDevice(@PathVariable UUID deviceId){
        Optional<Device> devDelete = devices.stream()
                .filter(dev-> dev.getDeviceId().equals(deviceId)).findFirst();

        if(devDelete.isPresent()){
            devices.remove(devDelete.get());
            return "device is deleted";
        }
        return "";
    }



}
