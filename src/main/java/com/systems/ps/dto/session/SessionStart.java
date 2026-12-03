package com.systems.ps.dto.session;

import com.systems.ps.enums.PlayMode;
import jakarta.validation.constraints.NotNull;

import java.util.UUID;

public record SessionStart(

        @NotNull(message = "device id is required")
        UUID deviceId,

        @NotNull(message = "play mode is required")
        PlayMode playMode
) {
}
