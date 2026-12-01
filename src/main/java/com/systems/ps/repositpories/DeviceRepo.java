package com.systems.ps.repositpories;

import com.systems.ps.entities.Device;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface DeviceRepo extends JpaRepository<Device, UUID> {
}
