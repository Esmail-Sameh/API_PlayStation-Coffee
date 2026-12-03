package com.systems.ps.dto.device;

import com.systems.ps.enums.DeviceType;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record DeviceCreate(

        @NotNull(message = "name is required")
        @Size(min = 2, max = 50, message = "min size is 2 and max is 50")
        String name,

        @NotNull(message = "type is required")
        DeviceType type,

        @NotNull(message = "single price is required")
        @Positive(message = "single price must be positive.")
        int singlePrice,

        @NotNull(message = "multi price is required")
        @Positive(message = "multi price must be positive.")
        int multiPrice
) {
}
