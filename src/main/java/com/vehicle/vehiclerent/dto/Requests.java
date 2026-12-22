package com.vehicle.vehiclerent.dto;
import jakarta.validation.constraints.*; import java.time.LocalDate; import java.time.LocalDateTime; import java.math.BigDecimal;
public final class Requests {
 private Requests() {}
 public record Login(@Email @NotBlank String email,@NotBlank String password) {}
 public record CompanyCreate(@NotBlank @Size(max=150) String name,@Size(max=100) String registrationNumber,@Email @NotBlank @Size(max=150) String email,String phone,String address) {}
 public record CompanyUpdate(@NotBlank @Size(max=150) String name,@Size(max=100) String registrationNumber,@Email @NotBlank @Size(max=150) String email,String phone,String address) {}
 public record UserCreate(@NotBlank @Size(max=150) String fullName,@Email @NotBlank String email,@NotBlank @Size(min=10) String password,String phone,@NotBlank String role) {}
 public record UserUpdate(@NotBlank @Size(max=150) String fullName,@Email @NotBlank String email,String phone) {}
 public record VehicleCreate(@NotBlank String registrationNumber,@NotBlank String make,@NotBlank String model,@Min(1900) @Max(2100) Integer manufactureYear,String color,@NotNull @Min(1) Integer seatingCapacity,String fuelType) {}
 public record DriverCreate(Long userId,@NotBlank String fullName,@NotBlank String licenseNumber,@NotBlank String phone,LocalDate licenseExpiryDate) {}
 public record BookingCreate(@NotBlank String destination,@NotBlank String tripPurpose,@NotNull LocalDateTime departureDate,@NotNull LocalDateTime returnDate,@NotNull @Min(1) Integer passengerCount) {}
 public record Approval(@NotNull Boolean approved,String comments) {}
 public record AllocationCreate(@NotNull Long bookingId,@NotNull Long vehicleId,@NotNull Long driverId) {}
 public record TripStart(@NotNull BigDecimal startingMileage) {}
 public record TripComplete(@NotNull BigDecimal endingMileage) {}
}
