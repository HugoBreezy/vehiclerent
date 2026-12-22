package com.vehicle.vehiclerent.security;
import jakarta.servlet.*;import jakarta.servlet.http.*;import java.io.IOException;import java.nio.charset.StandardCharsets;import org.springframework.security.access.AccessDeniedException;import org.springframework.stereotype.Component;
@Component
public class AccessDeniedHandler implements org.springframework.security.web.access.AccessDeniedHandler {
 @Override public void handle(HttpServletRequest req,HttpServletResponse res,AccessDeniedException ex)throws IOException{res.setStatus(403);res.setContentType("application/json");res.setCharacterEncoding(StandardCharsets.UTF_8.name());res.getWriter().write("{\"success\":false,\"message\":\"Access denied\",\"errors\":[],\"timestamp\":\""+java.time.LocalDateTime.now()+"\"}");}
}
