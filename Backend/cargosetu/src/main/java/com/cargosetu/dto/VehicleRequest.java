
package com.cargosetu.dto;

import com.cargosetu.enums.VehicleType;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;

import java.math.BigDecimal;

public record VehicleRequest(

        @NotBlank(message = "Vehicle number is required")
        @Pattern(
                regexp = "^[A-Z]{2}[0-9]{1,2}[A-Z]{0,3}[0-9]{4}$",
                message = "Invalid vehicle registration number"
        )
        String vehicleNumber,

        @NotNull(message = "Vehicle type is required")
        VehicleType vehicleType,

        @NotNull(message = "Vehicle capacity is required")
        @DecimalMin(value = "0.01", message = "Capacity must be greater than zero")
        BigDecimal capacityKg,

        @NotBlank(message = "Vehicle model is required")
        String vehicleModel,

        @NotNull(message = "All India permit status is required")
        Boolean allIndiaPermit

) {}
