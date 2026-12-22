package com.vehicle.vehiclerent.dto;
import java.time.LocalDateTime; import java.time.LocalDate; import java.math.BigDecimal;
public final class Views {
 private Views() {}
 public record Token(String accessToken,String tokenType,long expiresIn,UserView user) {}
 public record UserView(Long id,Long companyId,String fullName,String email,String phone,String role,String status) {}
 public record CompanyView(Long id,String name,String registrationNumber,String email,String phone,String address,boolean active,LocalDateTime createdAt) {}
 public record VehicleView(Long id,Long companyId,String registrationNumber,String make,String model,Integer manufactureYear,String color,Integer seatingCapacity,String fuelType,String status) {}
 public record DriverView(Long id,Long companyId,Long userId,String fullName,String licenseNumber,String phone,LocalDate licenseExpiryDate,String status) {}
 public record BookingView(Long id,Long companyId,Long employeeId,String destination,String tripPurpose,LocalDateTime departureDate,LocalDateTime returnDate,Integer passengerCount,String status,LocalDateTime createdAt) {}
 public record ApprovalView(Long id,Long bookingId,Long managerId,String decision,String comments,LocalDateTime decisionDate) {}
 public record AllocationView(Long id,Long companyId,Long bookingId,Long vehicleId,Long driverId,Long allocatedBy,String status,LocalDateTime allocatedAt) {}
 public record TripView(Long id,Long allocationId,LocalDateTime actualDeparture,LocalDateTime actualReturn,BigDecimal startingMileage,BigDecimal endingMileage,BigDecimal distanceCovered,String status) {}
 public record NotificationView(Long id,String message,boolean read,LocalDateTime createdAt) {}
 public record Dashboard(long totalVehicles,long availableVehicles,long allocatedVehicles,long vehiclesInUse,long vehiclesUnderMaintenance,long totalBookings,long pendingBookings,long approvedBookings,long rejectedBookings,long ongoingTrips,long completedTrips,long totalDrivers,long activeDrivers) {}
 public record VehicleMileage(Long vehicleId,String registrationNumber,java.math.BigDecimal distance,long completedTrips) {}
 public record VehicleUtilization(Long vehicleId,String registrationNumber,long assignedTrips,long completedTrips) {}
 public record DriverPerformance(Long driverId,String driverName,long assignedTrips,long completedTrips) {}
 public record AuditLogView(Long id,Long companyId,Long userId,String action,String tableName,Long recordId,String details,LocalDateTime createdAt) {}
}
