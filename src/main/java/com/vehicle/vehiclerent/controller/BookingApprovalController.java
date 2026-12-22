package com.vehicle.vehiclerent.controller;
import com.vehicle.vehiclerent.dto.*; import com.vehicle.vehiclerent.service.BookingService; import jakarta.validation.Valid; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/booking-approvals")
public class BookingApprovalController {
 private final BookingService service;public BookingApprovalController(BookingService service){this.service=service;}
 @GetMapping public ApiResponse<?> list(@RequestParam(required=false) Long companyId){return ApiResponse.ok("Booking approvals",service.approvals(companyId));}
 @PostMapping("/{bookingId}") public ApiResponse<Views.BookingView> decide(@PathVariable Long bookingId,@RequestParam(required=false) Long companyId,@Valid @RequestBody Requests.Approval r){return ApiResponse.ok("Booking reviewed",service.approve(bookingId,r,companyId));}
}
