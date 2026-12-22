package com.vehicle.vehiclerent.service;
import com.vehicle.vehiclerent.entity.User; import com.vehicle.vehiclerent.exception.ForbiddenException; import com.vehicle.vehiclerent.repository.UserRepository; import org.springframework.security.core.context.SecurityContextHolder; import org.springframework.stereotype.Service;
@Service
public class CurrentUserService {
 private final UserRepository users; public CurrentUserService(UserRepository users){this.users=users;}
 public User user(){String email=SecurityContextHolder.getContext().getAuthentication().getName();return users.findByEmailIgnoreCase(email).orElseThrow(()->new ForbiddenException("Authenticated account no longer exists"));}
 public Long companyId(){User u=user();if(u.getCompany()==null)throw new ForbiddenException("This operation requires a company account");if(!u.getCompany().isActive())throw new ForbiddenException("Company account is inactive");return u.getCompany().getId();}
 public boolean hasRole(String role){return user().getRole().getName().equals(role);}
 public Long scopedCompanyId(Long requested){User u=user();if(u.getRole().getName().equals("SYSTEM_ADMIN")){if(requested==null)throw new ForbiddenException("A company ID is required for this platform administrator operation");return requested;}if(u.getCompany()==null)throw new ForbiddenException("A company account is required");if(!u.getCompany().isActive())throw new ForbiddenException("Company account is inactive");if(requested!=null&&!requested.equals(u.getCompany().getId()))throw new ForbiddenException("Cross-company access is not allowed");return u.getCompany().getId();}
}
