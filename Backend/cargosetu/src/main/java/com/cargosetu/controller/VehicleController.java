
package com.cargosetu.controller;

import com.cargosetu.dto.VehicleRequest;
import com.cargosetu.dto.VehicleResponse;
import com.cargosetu.service.VehicleService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService vehicleService;

    public VehicleController(VehicleService vehicleService) {
        this.vehicleService = vehicleService;
    }

    // Register a new vehicle
    @PostMapping
    public ResponseEntity<VehicleResponse> registerVehicle(
            @Valid @RequestBody VehicleRequest request) {

        VehicleResponse response =
                vehicleService.registerVehicle(request);

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(response);
    }

    // Get vehicle by ID
    @GetMapping("/{id}")
    public ResponseEntity<VehicleResponse> getVehicleById(
            @PathVariable Long id) {

        VehicleResponse response =
                vehicleService.getVehicleById(id);

        return ResponseEntity.ok(response);
    }

    // Get all vehicles belonging to authenticated driver
    @GetMapping("/my")
    public ResponseEntity<List<VehicleResponse>> getMyVehicles() {

        List<VehicleResponse> vehicles =
                vehicleService.getMyVehicles();

        return ResponseEntity.ok(vehicles);
    }
}
