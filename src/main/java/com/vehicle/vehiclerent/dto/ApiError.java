package com.vehicle.vehiclerent.dto;
import java.time.LocalDateTime; import java.util.List;
public record ApiError(boolean success,String message,List<String> errors,LocalDateTime timestamp) {}
