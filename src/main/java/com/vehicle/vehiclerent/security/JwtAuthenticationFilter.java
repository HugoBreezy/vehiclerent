package com.vehicle.vehiclerent.security;
import jakarta.servlet.*; import jakarta.servlet.http.*; import java.io.IOException; import org.springframework.security.core.context.SecurityContextHolder; import org.springframework.security.authentication.UsernamePasswordAuthenticationToken; import org.springframework.security.web.authentication.WebAuthenticationDetailsSource; import org.springframework.security.core.userdetails.UserDetails; import org.springframework.stereotype.Component; import org.springframework.web.filter.OncePerRequestFilter;
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {
 private final JwtService jwt; private final CustomUserDetailsService users;private final TokenRevocationService revocations;
 public JwtAuthenticationFilter(JwtService jwt,CustomUserDetailsService users,TokenRevocationService revocations){this.jwt=jwt;this.users=users;this.revocations=revocations;}
 @Override protected void doFilterInternal(HttpServletRequest request,HttpServletResponse response,FilterChain chain)throws ServletException,IOException{
  String header=request.getHeader("Authorization");
  if(header!=null&&header.startsWith("Bearer ")&&SecurityContextHolder.getContext().getAuthentication()==null){try{String token=header.substring(7);String email=jwt.username(token);UserDetails detail=users.loadUserByUsername(email);if(detail.isEnabled()&&!revocations.isRevoked(token)&&jwt.valid(token,detail)){var auth=new UsernamePasswordAuthenticationToken(detail,null,detail.getAuthorities());auth.setDetails(new WebAuthenticationDetailsSource().buildDetails(request));SecurityContextHolder.getContext().setAuthentication(auth);}}catch(RuntimeException ignored){SecurityContextHolder.clearContext();}}
  chain.doFilter(request,response);
 }
}
