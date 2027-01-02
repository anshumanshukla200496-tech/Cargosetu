
package com.cargosetu.repository;

import com.cargosetu.entity.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;
@Repository
public interface VehicleRepository extends JpaRepository<Vehicle, Long> {

    boolean existsByVehicleNumber(String vehicleNumber);
    List<Vehicle> findByDriver_User_Id(Long userId);

    Optional<Vehicle> findByIdAndDriver_User_Id(
            Long vehicleId,
            Long userId
    );
}
