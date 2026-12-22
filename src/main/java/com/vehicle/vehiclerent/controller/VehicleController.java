package com.vehicle.vehiclerent.controller;
import com.vehicle.vehiclerent.dto.*; import com.vehicle.vehiclerent.service.VehicleService; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/vehicles")
public class VehicleController {
 private final VehicleService service;public VehicleController(VehicleService service){this.service=service;}
 @GetMapping public ApiResponse<?> list(@RequestParam(required=false) Long companyId){return ApiResponse.ok("Vehicles",service.list(companyId));}
 @PostMapping public ResponseEntity<ApiResponse<Views.VehicleView>> create(@RequestParam(required=false) Long companyId,@Valid @RequestBody Requests.VehicleCreate r){return ResponseEntity.status(201).body(ApiResponse.ok("Vehicle registered",service.create(companyId,r)));}
 @PatchMapping("/{id}/status") public ApiResponse<Views.VehicleView> status(@PathVariable Long id,@RequestParam(required=false) Long companyId,@RequestParam String value){return ApiResponse.ok("Vehicle status updated",service.status(id,companyId,value));}
}
