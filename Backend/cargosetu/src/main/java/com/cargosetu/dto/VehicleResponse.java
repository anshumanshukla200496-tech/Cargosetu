package com.cargosetu.dto;

import com.cargosetu.enums.VehicleType;
import java.math.BigDecimal;
import java.time.LocalDateTime;

public record VehicleResponse(
        Long id,
        String vehicleNumber,
        VehicleType vehicleType,
        BigDecimal capacityKg,
        String vehicleModel,
        Boolean allIndiaPermit,
        Boolean active,
        LocalDateTime createdAt
) {}