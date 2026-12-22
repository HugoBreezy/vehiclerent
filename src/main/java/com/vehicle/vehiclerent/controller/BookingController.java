package com.vehicle.vehiclerent.controller;
import com.vehicle.vehiclerent.dto.*; import com.vehicle.vehiclerent.service.BookingService; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/bookings")
public class BookingController {
 private final BookingService service;public BookingController(BookingService service){this.service=service;}
 @PostMapping public ResponseEntity<ApiResponse<Views.BookingView>> create(@Valid @RequestBody Requests.BookingCreate r){return ResponseEntity.status(201).body(ApiResponse.ok("Booking submitted",service.create(r)));}
 @GetMapping public ApiResponse<?> list(@RequestParam(required=false) Long companyId){return ApiResponse.ok("Bookings",service.list(companyId));}
 @PostMapping("/{id}/cancel") public ApiResponse<Views.BookingView> cancel(@PathVariable Long id,@RequestParam(required=false) Long companyId){return ApiResponse.ok("Booking cancelled",service.cancel(id,companyId));}
}
