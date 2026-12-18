
package com.techforge.studentapi.service;

import com.techforge.studentapi.dto.VehicleRequest;
import com.techforge.studentapi.model.Vehicle;
import com.techforge.studentapi.repository.VehicleRepository;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class VehicleService {

    private final VehicleRepository repository;

    public VehicleService(VehicleRepository repository) {
        this.repository = repository;
    }

    // GET ALL VEHICLES / SEARCH VEHICLES
    public List<Vehicle> getAll(String keyword) {

        if (keyword == null || keyword.isBlank()) {
            return repository.findAll();
        }

        return repository
                .findByBrandContainingIgnoreCaseOrModelContainingIgnoreCase(
                        keyword.trim(), keyword.trim());
    }

    // GET VEHICLE BY ID
    public Vehicle getById(Long id) {

        return repository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Vehicle not found with id: " + id));
    }

    // ADD NEW VEHICLE
    public Vehicle create(VehicleRequest request) {

        String registrationNumber =
                request.registrationNumber().trim().toUpperCase();

        if (repository.existsByRegistrationNumber(registrationNumber)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "A vehicle with this registration number already exists");
        }

        Vehicle vehicle = new Vehicle(
                request.brand().trim(),
                request.model().trim(),
                request.vehicleType().trim(),
                request.fuelType().trim(),
                request.manufacturingYear(),
                request.price(),
                registrationNumber
        );

        return repository.save(vehicle);
    }

    // UPDATE EXISTING VEHICLE
    public Vehicle update(Long id, VehicleRequest request) {

        Vehicle vehicle = getById(id);

        String registrationNumber =
                request.registrationNumber().trim().toUpperCase();

        if (repository.existsByRegistrationNumberAndVehicleIdNot(
                registrationNumber, id)) {

            throw new ResponseStatusException(
                    HttpStatus.CONFLICT,
                    "Another vehicle already uses this registration number");
        }

        vehicle.setBrand(request.brand().trim());
        vehicle.setModel(request.model().trim());
        vehicle.setVehicleType(request.vehicleType().trim());
        vehicle.setFuelType(request.fuelType().trim());
        vehicle.setManufacturingYear(request.manufacturingYear());
        vehicle.setPrice(request.price());
        vehicle.setRegistrationNumber(registrationNumber);

        return repository.save(vehicle);
    }

    // DELETE VEHICLE
    public void delete(Long id) {

        Vehicle vehicle = getById(id);

        repository.delete(vehicle);
    }
}
