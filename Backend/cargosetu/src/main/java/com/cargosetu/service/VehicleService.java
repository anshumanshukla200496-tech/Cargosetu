
package com.cargosetu.service;

import com.cargosetu.dto.VehicleRequest;
import com.cargosetu.dto.VehicleResponse;

import java.util.List;

public interface VehicleService {

    VehicleResponse registerVehicle(VehicleRequest request);

    VehicleResponse getVehicleById(Long vehicleId);

    List<VehicleResponse> getMyVehicles();

}

