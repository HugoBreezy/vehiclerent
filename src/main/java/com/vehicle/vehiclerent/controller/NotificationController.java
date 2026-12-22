package com.vehicle.vehiclerent.controller;
import com.vehicle.vehiclerent.dto.*; import com.vehicle.vehiclerent.service.NotificationService; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/notifications")
public class NotificationController {
 private final NotificationService service;public NotificationController(NotificationService service){this.service=service;}
 @GetMapping public ApiResponse<?> list(@RequestParam(defaultValue="false") boolean unread){return ApiResponse.ok("Notifications",service.list(unread));}
 @PatchMapping("/{id}/read") public ApiResponse<Views.NotificationView> read(@PathVariable Long id){return ApiResponse.ok("Notification marked read",service.markRead(id));}
 @PostMapping("/read-all") public ApiResponse<Integer> readAll(){return ApiResponse.ok("Unread notifications marked read",service.markAllRead());}
}
