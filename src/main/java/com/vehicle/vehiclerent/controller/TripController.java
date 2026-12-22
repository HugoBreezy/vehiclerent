package com.vehicle.vehiclerent.controller;
import com.vehicle.vehiclerent.dto.*; import com.vehicle.vehiclerent.service.TripService; import jakarta.validation.Valid; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/trips")
public class TripController {
 private final TripService service;public TripController(TripService service){this.service=service;}
 @GetMapping public ApiResponse<?> list(@RequestParam(required=false) Long companyId){return ApiResponse.ok("Trips",service.list(companyId));}
 @GetMapping("/{id}") public ApiResponse<Views.TripView> get(@PathVariable Long id,@RequestParam(required=false) Long companyId){return ApiResponse.ok("Trip",service.get(id,companyId));}
 @PostMapping("/{id}/start") public ApiResponse<Views.TripView> start(@PathVariable Long id,@RequestParam(required=false) Long companyId,@Valid @RequestBody Requests.TripStart r){return ApiResponse.ok("Trip started",service.start(id,companyId,r));}
 @PostMapping("/{id}/complete") public ApiResponse<Views.TripView> complete(@PathVariable Long id,@RequestParam(required=false) Long companyId,@Valid @RequestBody Requests.TripComplete r){return ApiResponse.ok("Trip completed",service.complete(id,companyId,r));}
}
