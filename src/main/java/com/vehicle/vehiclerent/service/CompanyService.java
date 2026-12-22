package com.vehicle.vehiclerent.service;
import com.vehicle.vehiclerent.dto.*; import com.vehicle.vehiclerent.entity.Company; import com.vehicle.vehiclerent.exception.*; import com.vehicle.vehiclerent.repository.CompanyRepository; import org.springframework.stereotype.Service; import org.springframework.transaction.annotation.Transactional; import java.util.List;
@Service
public class CompanyService {
 private final CompanyRepository companies; private final CurrentUserService current; private final AuditLogService audit;
 public CompanyService(CompanyRepository companies,CurrentUserService current,AuditLogService audit){this.companies=companies;this.current=current;this.audit=audit;}
 @Transactional public Views.CompanyView create(Requests.CompanyCreate r){requireAdmin();if(companies.existsByEmailIgnoreCase(r.email()))throw new BadRequestException("Company email already exists");if(r.registrationNumber()!=null&&companies.existsByRegistrationNumberIgnoreCase(r.registrationNumber()))throw new BadRequestException("Registration number already exists");Company c=new Company();copy(c,r.name(),r.registrationNumber(),r.email(),r.phone(),r.address());c=companies.save(c);audit.record(current.user(),"COMPANY_CREATED","companies",c.getId(),c.getName());return view(c);}
 @Transactional(readOnly=true) public List<Views.CompanyView> list(){requireAdmin();return companies.findAll().stream().map(this::view).toList();}
 @Transactional(readOnly=true) public Views.CompanyView get(Long id){requireAdmin();return view(companies.findById(id).orElseThrow(()->new ResourceNotFoundException("Company not found")));}
 @Transactional(readOnly=true) public Views.CompanyView getForUser(Long id){if(!current.hasRole("SYSTEM_ADMIN")&&!current.companyId().equals(id))throw new ForbiddenException("Cross-company access is not allowed");return view(companies.findById(id).orElseThrow(()->new ResourceNotFoundException("Company not found")));}
 @Transactional public Views.CompanyView update(Long id,Requests.CompanyUpdate r){requireAdmin();Company c=companies.findById(id).orElseThrow(()->new ResourceNotFoundException("Company not found"));copy(c,r.name(),r.registrationNumber(),r.email(),r.phone(),r.address());audit.record(current.user(),"COMPANY_UPDATED","companies",id,"Company profile updated");return view(c);}
 @Transactional public Views.CompanyView activate(Long id,boolean active){requireAdmin();Company c=companies.findById(id).orElseThrow(()->new ResourceNotFoundException("Company not found"));c.setActive(active);audit.record(current.user(),active?"COMPANY_ACTIVATED":"COMPANY_DEACTIVATED","companies",id,null);return view(c);}
 public Company entity(Long id){return companies.findById(id).orElseThrow(()->new ResourceNotFoundException("Company not found"));}
 private void requireAdmin(){if(!current.hasRole("SYSTEM_ADMIN"))throw new ForbiddenException("Only system administrators may manage companies");}
 private void copy(Company c,String n,String reg,String email,String phone,String address){c.setName(n);c.setRegistrationNumber(reg);c.setEmail(email);c.setPhone(phone);c.setAddress(address);}
 private Views.CompanyView view(Company c){return new Views.CompanyView(c.getId(),c.getName(),c.getRegistrationNumber(),c.getEmail(),c.getPhone(),c.getAddress(),c.isActive(),c.getCreatedAt());}
}
