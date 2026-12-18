
package com.techforge.studentapi.dto;

import jakarta.validation.constraints.*;
import java.math.BigDecimal;

public record VehicleRequest(

        @NotBlank(message = "Brand is required")
        @Size(max = 50, message = "Brand cannot exceed 50 characters")
        String brand,

        @NotBlank(message = "Model is required")
        @Size(max = 50, message = "Model cannot exceed 50 characters")
        String model,

        @NotBlank(message = "Vehicle type is required")
        @Size(max = 50, message = "Vehicle type cannot exceed 50 characters")
        String vehicleType,

        @NotBlank(message = "Fuel type is required")
        @Size(max = 30, message = "Fuel type cannot exceed 30 characters")
        String fuelType,

        @NotNull(message = "Manufacturing year is required")
        @Min(value = 1900, message = "Invalid manufacturing year")
        @Max(value = 2100, message = "Invalid manufacturing year")
        Integer manufacturingYear,

        @NotNull(message = "Price is required")
        @DecimalMin(value = "0.01", message = "Price must be greater than zero")
        BigDecimal price,

        @NotBlank(message = "Registration number is required")
        @Size(max = 20, message = "Registration number cannot exceed 20 characters")
        String registrationNumber

) {}
