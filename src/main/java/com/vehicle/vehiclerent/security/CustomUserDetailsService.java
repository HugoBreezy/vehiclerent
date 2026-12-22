package com.vehicle.vehiclerent.security;
import com.vehicle.vehiclerent.entity.User; import com.vehicle.vehiclerent.repository.UserRepository; import org.springframework.security.core.userdetails.*; import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
@Service
public class CustomUserDetailsService implements UserDetailsService {
 private final UserRepository users;
 public CustomUserDetailsService(UserRepository users){this.users=users;}
 @Override @Transactional(readOnly=true) public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
  User u=users.findByEmailIgnoreCase(email).orElseThrow(()->new UsernameNotFoundException("Invalid email or password"));
  boolean companyDisabled=u.getCompany()!=null&&!u.getCompany().isActive();
  return org.springframework.security.core.userdetails.User.withUsername(u.getEmail()).password(u.getPasswordHash()).authorities("ROLE_"+u.getRole().getName()).disabled(u.getStatus()!=com.vehicle.vehiclerent.enums.UserStatus.ACTIVE||companyDisabled).build();
 }
}
