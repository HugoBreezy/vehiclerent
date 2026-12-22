package com.vehicle.vehiclerent.controller;
import com.vehicle.vehiclerent.dto.*; import com.vehicle.vehiclerent.service.UserService; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/users")
public class UserController {
 private final UserService users;public UserController(UserService users){this.users=users;}
 @GetMapping("/me") public ApiResponse<Views.UserView> me(){return ApiResponse.ok("Current profile",users.me());}
 @GetMapping public ApiResponse<?> list(@RequestParam(required=false) Long companyId,@RequestParam(required=false) String q){return ApiResponse.ok("Users",users.list(companyId,q));}
 @GetMapping("/{id}") public ApiResponse<Views.UserView> get(@PathVariable Long id,@RequestParam(required=false) Long companyId){return ApiResponse.ok("User",users.get(id,companyId));}
 @PostMapping public ResponseEntity<ApiResponse<Views.UserView>> create(@RequestParam(required=false) Long companyId,@Valid @RequestBody Requests.UserCreate r){return ResponseEntity.status(201).body(ApiResponse.ok("User created",users.create(companyId,r)));}
 @PutMapping("/{id}") public ApiResponse<Views.UserView> update(@PathVariable Long id,@RequestParam(required=false) Long companyId,@Valid @RequestBody Requests.UserUpdate r){return ApiResponse.ok("User updated",users.update(id,companyId,r));}
 @PatchMapping("/{id}/status") public ApiResponse<Views.UserView> status(@PathVariable Long id,@RequestParam(required=false) Long companyId,@RequestParam String value){return ApiResponse.ok("Account status updated",users.setStatus(id,companyId,value));}
}
