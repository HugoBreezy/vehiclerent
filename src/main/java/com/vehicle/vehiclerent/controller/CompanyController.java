package com.vehicle.vehiclerent.controller;
import com.vehicle.vehiclerent.dto.*; import com.vehicle.vehiclerent.service.*; import jakarta.validation.Valid; import org.springframework.http.*; import org.springframework.web.bind.annotation.*;
@RestController @RequestMapping("/api/companies")
public class CompanyController {
 private final CompanyService companies;private final CurrentUserService current;
 public CompanyController(CompanyService companies,CurrentUserService current){this.companies=companies;this.current=current;}
 @PostMapping public ResponseEntity<ApiResponse<Views.CompanyView>> create(@Valid @RequestBody Requests.CompanyCreate r){return ResponseEntity.status(201).body(ApiResponse.ok("Company registered",companies.create(r)));}
 @GetMapping public ApiResponse<?> list(){return ApiResponse.ok("Companies",companies.list());}
 @GetMapping("/current") public ApiResponse<Views.CompanyView> current(){return ApiResponse.ok("Company",companies.getForUser(current.companyId()));}
 @GetMapping("/{id}") public ApiResponse<Views.CompanyView> get(@PathVariable Long id){return ApiResponse.ok("Company",companies.get(id));}
 @PutMapping("/{id}") public ApiResponse<Views.CompanyView> update(@PathVariable Long id,@Valid @RequestBody Requests.CompanyUpdate r){return ApiResponse.ok("Company updated",companies.update(id,r));}
 @PatchMapping("/{id}/active") public ApiResponse<Views.CompanyView> active(@PathVariable Long id,@RequestParam boolean value){return ApiResponse.ok("Company status updated",companies.activate(id,value));}
}
