package com.vehicle.vehiclerent.controller;
import com.vehicle.vehiclerent.dto.*; import com.vehicle.vehiclerent.service.DriverService; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/drivers")
public class DriverController {
 private final DriverService service;public DriverController(DriverService service){this.service=service;}
 @GetMapping public ApiResponse<?> list(@RequestParam(required=false) Long companyId){return ApiResponse.ok("Drivers",service.list(companyId));}
 @PostMapping public ResponseEntity<ApiResponse<Views.DriverView>> create(@RequestParam(required=false) Long companyId,@Valid @RequestBody Requests.DriverCreate r){return ResponseEntity.status(201).body(ApiResponse.ok("Driver registered",service.create(companyId,r)));}
 @PatchMapping("/{id}/status") public ApiResponse<Views.DriverView> status(@PathVariable Long id,@RequestParam(required=false) Long companyId,@RequestParam String value){return ApiResponse.ok("Driver status updated",service.status(id,companyId,value));}
}
