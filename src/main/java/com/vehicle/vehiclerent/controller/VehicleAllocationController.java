package com.vehicle.vehiclerent.controller;
import com.vehicle.vehiclerent.dto.*; import com.vehicle.vehiclerent.service.VehicleAllocationService; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/vehicle-allocations")
public class VehicleAllocationController {
 private final VehicleAllocationService service;public VehicleAllocationController(VehicleAllocationService service){this.service=service;}
 @GetMapping public ApiResponse<?> list(@RequestParam(required=false) Long companyId){return ApiResponse.ok("Allocations",service.list(companyId));}
 @PostMapping public ResponseEntity<ApiResponse<Views.AllocationView>> create(@RequestParam(required=false) Long companyId,@Valid @RequestBody Requests.AllocationCreate r){return ResponseEntity.status(201).body(ApiResponse.ok("Vehicle allocated",service.allocate(companyId,r)));}
 @PostMapping("/{id}/cancel") public ApiResponse<Views.AllocationView> cancel(@PathVariable Long id,@RequestParam(required=false) Long companyId){return ApiResponse.ok("Allocation cancelled and retained as history",service.cancel(id,companyId));}
}
