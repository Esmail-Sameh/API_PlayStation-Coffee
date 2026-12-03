package com.systems.ps.dto.session;

import com.systems.ps.enums.PlayMode;
import jakarta.validation.constraints.NotNull;

public record PlayModeRequest(
        @NotNull(message = "play mode is required")
        PlayMode playMode
) {
}
