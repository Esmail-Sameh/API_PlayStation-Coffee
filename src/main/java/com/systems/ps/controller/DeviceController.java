package com.systems.ps.controller;

import com.systems.ps.abstracts.DeviceServise;
import com.systems.ps.dto.device.DeviceCreate;
import com.systems.ps.dto.device.DeviceUpdate;
import com.systems.ps.entities.Device;
import com.systems.ps.shared.error.GlobalResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/v1/device")
public class DeviceController {


    @Autowired
    private DeviceServise deviceServise;

    @GetMapping
    public ResponseEntity<GlobalResponse<List<Device>>> getAllDevices() {
        var devices = deviceServise.getAllDevices();
        return new ResponseEntity<>(new GlobalResponse<>(devices), HttpStatus.OK);
    }

    @GetMapping("/{deviceId}")
    public ResponseEntity<GlobalResponse<Device>> getOneDevice(
            @PathVariable @Valid UUID deviceId) {
        Device device = deviceServise.getOneDevice(deviceId);

        return new ResponseEntity<>(new GlobalResponse<>(device), HttpStatus.OK);
    }

    @PostMapping
    public ResponseEntity<GlobalResponse<Device>> CreateDevice(
            @RequestBody @Valid DeviceCreate device) {
        Device createdDevice = deviceServise.CreateDevice(device);
        return new ResponseEntity<>(new GlobalResponse<>(createdDevice), HttpStatus.CREATED);
    }

    @PutMapping("/{deviceId}")
    public ResponseEntity<GlobalResponse<Device>> UpdateDevice(
            @RequestBody @Valid DeviceUpdate device,
            @PathVariable @Valid UUID deviceId) {
        Device devUpdate = deviceServise.UpdateDevice(device, deviceId);
        return new ResponseEntity<>(new GlobalResponse<>(devUpdate), HttpStatus.OK);
    }

    @DeleteMapping("/{deviceId}")
    public ResponseEntity<GlobalResponse<String>> DeleteDevice(@PathVariable @Valid UUID deviceId) {
        String text = deviceServise.DeleteDevice(deviceId);

        if (text.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(new GlobalResponse<>("device is deleted"), HttpStatus.OK);


    }
}
