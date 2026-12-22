package com.vehicle.vehiclerent.security;
import io.jsonwebtoken.*; import io.jsonwebtoken.security.Keys; import javax.crypto.SecretKey; import java.nio.charset.StandardCharsets; import java.time.Instant; import java.util.Date;
import org.springframework.beans.factory.annotation.Value; import org.springframework.stereotype.Service; import org.springframework.security.core.userdetails.UserDetails;
@Service
public class JwtService {
 private final SecretKey key; private final long expirationMs;
 public JwtService(@Value("${app.jwt.secret}") String secret,@Value("${app.jwt.expiration-ms}") long expirationMs){ if(secret.getBytes(StandardCharsets.UTF_8).length<32) throw new IllegalArgumentException("JWT secret must be at least 32 bytes"); this.key=Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)); this.expirationMs=expirationMs; }
 public String generate(UserDetails user,Long userId,Long companyId,String role){Instant now=Instant.now();return Jwts.builder().subject(user.getUsername()).claim("uid",userId).claim("companyId",companyId).claim("role",role).issuedAt(Date.from(now)).expiration(Date.from(now.plusMillis(expirationMs))).signWith(key).compact();}
 public String username(String token){return claims(token).getSubject();}
 public boolean valid(String token,UserDetails user){try{return username(token).equalsIgnoreCase(user.getUsername())&&!claims(token).getExpiration().before(new Date());}catch(JwtException|IllegalArgumentException ex){return false;}}
 public Instant expiresAt(String token){return claims(token).getExpiration().toInstant();}
 public long expirationSeconds(){return expirationMs/1000;}
 private Claims claims(String token){return Jwts.parser().verifyWith(key).build().parseSignedClaims(token).getPayload();}
}
