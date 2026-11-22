package com.systems.ps.entities;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Device {

    private UUID deviceId;
    private String name;
    private String type;
    private String status;
    private int hourPrice;
}
