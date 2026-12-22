package com.vehicle.vehiclerent.controller;
import com.vehicle.vehiclerent.dto.*; import com.vehicle.vehiclerent.service.AuthenticationService; import com.vehicle.vehiclerent.security.TokenRevocationService; import jakarta.validation.Valid; import org.springframework.http.ResponseEntity; import org.springframework.web.bind.annotation.*;
import io.swagger.v3.oas.annotations.security.SecurityRequirements; import io.swagger.v3.oas.annotations.security.SecurityRequirement;
@RestController @RequestMapping("/api/auth")
public class AuthenticationController {
 private final AuthenticationService service;private final TokenRevocationService revocations;public AuthenticationController(AuthenticationService service,TokenRevocationService revocations){this.service=service;this.revocations=revocations;}
 @SecurityRequirements
 @PostMapping("/login") public ResponseEntity<ApiResponse<Views.Token>> login(@Valid @RequestBody Requests.Login r){return ResponseEntity.ok(ApiResponse.ok("Authenticated",service.login(r)));}
 @SecurityRequirement(name="bearerAuth")
 @GetMapping("/me") public ApiResponse<Views.UserView> me(){return ApiResponse.ok("Current profile",service.me());}
 @SecurityRequirement(name="bearerAuth")
 @PostMapping("/logout") public ResponseEntity<Void> logout(@RequestHeader("Authorization") String authorization){revocations.revoke(authorization.substring(7));return ResponseEntity.noContent().build();}
}
