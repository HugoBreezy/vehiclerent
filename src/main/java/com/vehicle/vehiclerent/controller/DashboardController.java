package com.vehicle.vehiclerent.controller;
import com.vehicle.vehiclerent.dto.*; import com.vehicle.vehiclerent.service.DashboardService; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/dashboard")
public class DashboardController {
 private final DashboardService service;public DashboardController(DashboardService service){this.service=service;}
 @GetMapping public ApiResponse<Views.Dashboard> stats(@RequestParam(required=false) Long companyId){return ApiResponse.ok("Dashboard statistics",service.stats(companyId));}
}
