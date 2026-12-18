
package com.techforge.studentapi.controller;

import com.techforge.studentapi.dto.VehicleRequest;
import com.techforge.studentapi.model.Vehicle;
import com.techforge.studentapi.service.VehicleService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehicles")
public class VehicleController {

    private final VehicleService service;

    public VehicleController(VehicleService service) {
        this.service = service;
    }

    // GET ALL VEHICLES / SEARCH VEHICLES
    @GetMapping
    public List<Vehicle> getAllVehicles(
            @RequestParam(required = false) String keyword) {
        return service.getAll(keyword);
    }

    // GET VEHICLE BY ID
    @GetMapping("/{id}")
    public Vehicle getVehicleById(@PathVariable Long id) {
        return service.getById(id);
    }

    // ADD NEW VEHICLE
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Vehicle createVehicle(
            @Valid @RequestBody VehicleRequest request) {
        return service.create(request);
    }

    // UPDATE VEHICLE
    @PutMapping("/{id}")
    public Vehicle updateVehicle(
            @PathVariable Long id,
            @Valid @RequestBody VehicleRequest request) {
        return service.update(id, request);
    }

    // DELETE VEHICLE
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteVehicle(@PathVariable Long id) {
        service.delete(id);
    }
}
