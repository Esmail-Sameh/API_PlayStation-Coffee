package com.systems.ps.dto.product;

import jakarta.persistence.Column;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public record ProductCreate(

        @NotNull(message = "name is required")
        @Size(min = 2, max = 150, message = "min size is 2 and max is 150")
        String name,

        @NotNull(message = "price is required")
        @Positive(message = "multi price must be positive")
        int price,

        @Column(name = "is_active", nullable = false, length = 10)
        boolean isActive
) {
}
