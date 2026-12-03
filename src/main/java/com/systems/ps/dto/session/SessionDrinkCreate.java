package com.systems.ps.dto.session;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.util.UUID;

public record SessionDrinkCreate(

        @NotNull(message = "drink is required")
        UUID drink,

        @Positive(message = "quantity must be positive")
        @NotNull(message = "quantity is required")
        int quantity
) {
}
