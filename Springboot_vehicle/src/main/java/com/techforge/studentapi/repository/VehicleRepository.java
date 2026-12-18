package com.techforge.studentapi.repository;
import java.util.List;
import com.techforge.studentapi.model.Vehicle;
import org.springframework.data.jpa.repository.JpaRepository;

public interface VehicleRepository
        extends JpaRepository<Vehicle, Long> {

    List<Vehicle> findByBrandContainingIgnoreCaseOrModelContainingIgnoreCase(
            String brand, String model);

    boolean existsByRegistrationNumber(String registrationNumber);

    boolean existsByRegistrationNumberAndVehicleIdNot(
            String registrationNumber, Long vehicleId);
}