package com.vehicle.vehiclerent.controller;
import com.vehicle.vehiclerent.dto.*;import com.vehicle.vehiclerent.service.AuditLogService;import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/audit-logs")
public class AuditLogController {
 private final AuditLogService service;public AuditLogController(AuditLogService service){this.service=service;}
 @GetMapping public ApiResponse<?> list(@RequestParam(required=false) Long companyId){return ApiResponse.ok("Audit history",service.companyLogs(companyId));}
}
