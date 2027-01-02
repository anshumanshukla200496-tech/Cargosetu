
package com.cargosetu.entity;

import com.cargosetu.enums.VehicleType;
import jakarta.persistence.*;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.Setter;
import org.hibernate.annotations.CreationTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(
        name = "vehicles",
        uniqueConstraints = {
                @UniqueConstraint(
                        name = "uk_vehicle_number",
                        columnNames = "vehicle_number"
                )
        }
)
@Getter
@Setter
public class Vehicle {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotNull
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "driver_id", nullable = false)
    private DriverProfile driver;

    @NotBlank
    @Pattern(
            regexp = "^[A-Z]{2}[0-9]{1,2}[A-Z]{0,3}[0-9]{4}$",
            message = "Invalid vehicle registration number"
    )
    @Column(name = "vehicle_number", nullable = false, unique = true)
    private String vehicleNumber;

    @NotNull
    @Enumerated(EnumType.STRING)
    @Column(name = "vehicle_type", nullable = false)
    private VehicleType vehicleType;

    @NotNull
    @DecimalMin(value = "0.01")
    @Column(name = "capacity_kg", nullable = false)
    private BigDecimal capacityKg;

    @NotBlank
    @Column(name = "vehicle_model", nullable = false)
    private String vehicleModel;

    @Column(name = "all_india_permit", nullable = false)
    private Boolean allIndiaPermit = false;

    @Column(nullable = false)
    private Boolean active = true;

    @CreationTimestamp
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;
}

