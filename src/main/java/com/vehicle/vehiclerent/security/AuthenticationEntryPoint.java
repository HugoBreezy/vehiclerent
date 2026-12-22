package com.vehicle.vehiclerent.security;
import jakarta.servlet.*; import jakarta.servlet.http.*; import java.io.IOException; import java.nio.charset.StandardCharsets; import org.springframework.security.core.AuthenticationException; import org.springframework.stereotype.Component;
@Component
public class AuthenticationEntryPoint implements org.springframework.security.web.AuthenticationEntryPoint {
 @Override public void commence(HttpServletRequest req,HttpServletResponse res,AuthenticationException ex)throws IOException{res.setStatus(401);res.setContentType("application/json");res.setCharacterEncoding(StandardCharsets.UTF_8.name());res.getWriter().write("{\"success\":false,\"message\":\"Authentication required\",\"errors\":[],\"timestamp\":\""+java.time.LocalDateTime.now()+"\"}");}
}
