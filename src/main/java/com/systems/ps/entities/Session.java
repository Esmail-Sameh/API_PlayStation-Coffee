package com.systems.ps.entities;

import com.fasterxml.jackson.annotation.JsonProperty;
import com.systems.ps.enums.PlayMode;
import com.systems.ps.enums.SessionStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Table(name = "session")
@Entity
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Session {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @UuidGenerator
    private UUID id;

    @Column(name = "start_date", nullable = false)
    private LocalDateTime startTime;

    @Column(name = "end_date")
    private LocalDateTime endTime;

    @Column(name = "time_cost", nullable = false, scale = 2)
    private double timeCost = 0;

    @Column(name = "drink_cost", nullable = false, scale = 2)
    private double drinkCost = 0;

    @Column(name = "total_cost", scale = 2)
    private double totalCost;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    private SessionStatus status = SessionStatus.OPEN;

    @Enumerated(EnumType.STRING)
    @Column(name = "play_mode", nullable = false)
    private PlayMode playMode = PlayMode.SINGLE;

    @ManyToOne(fetch = FetchType.LAZY, optional = false)
    @JoinColumn(name = "device", nullable = false)
    @JsonProperty("device_id")
    private Device device;

    public UUID getDevice() {
        return this.device.getDeviceId();
    }

}
