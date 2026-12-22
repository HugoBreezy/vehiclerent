package com.vehicle.vehiclerent.service;
import com.vehicle.vehiclerent.dto.Requests; import com.vehicle.vehiclerent.dto.Views; import com.vehicle.vehiclerent.entity.User; import com.vehicle.vehiclerent.repository.UserRepository; import com.vehicle.vehiclerent.security.JwtService; import org.springframework.security.authentication.*; import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.core.AuthenticationException;
@Service
public class AuthenticationService {
 private final AuthenticationManager authentication; private final UserRepository users; private final JwtService jwt;
 public AuthenticationService(AuthenticationManager authentication,UserRepository users,JwtService jwt){this.authentication=authentication;this.users=users;this.jwt=jwt;}
 @Transactional(readOnly=true) public Views.Token login(Requests.Login request){try{authentication.authenticate(new UsernamePasswordAuthenticationToken(request.email(),request.password()));}catch(AuthenticationException e){throw new BadCredentialsException("Invalid email or password");}User u=users.findByEmailIgnoreCase(request.email()).orElseThrow(()->new BadCredentialsException("Invalid email or password"));String token=jwt.generate(org.springframework.security.core.userdetails.User.withUsername(u.getEmail()).password(u.getPasswordHash()).authorities("ROLE_"+u.getRole().getName()).build(),u.getId(),u.getCompany()==null?null:u.getCompany().getId(),u.getRole().getName());return new Views.Token(token,"Bearer",jwt.expirationSeconds(),view(u));}
 @Transactional(readOnly=true) public Views.UserView me(){String email=org.springframework.security.core.context.SecurityContextHolder.getContext().getAuthentication().getName();return users.findByEmailIgnoreCase(email).map(this::view).orElseThrow();}
 private Views.UserView view(User u){return new Views.UserView(u.getId(),u.getCompany()==null?null:u.getCompany().getId(),u.getFullName(),u.getEmail(),u.getPhone(),u.getRole().getName(),u.getStatus().name());}
}
