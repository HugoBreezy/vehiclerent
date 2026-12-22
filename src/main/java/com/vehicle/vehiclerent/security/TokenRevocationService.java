package com.vehicle.vehiclerent.security;
import org.springframework.stereotype.Service;import java.nio.charset.StandardCharsets;import java.security.MessageDigest;import java.security.NoSuchAlgorithmException;import java.time.Instant;import java.util.HexFormat;import java.util.concurrent.ConcurrentHashMap;
@Service
public class TokenRevocationService {
 private final ConcurrentHashMap<String,Instant> revoked=new ConcurrentHashMap<>();private final JwtService jwt;
 public TokenRevocationService(JwtService jwt){this.jwt=jwt;}
 public void revoke(String token){Instant expiry=jwt.expiresAt(token);if(expiry.isAfter(Instant.now())){prune();if(revoked.size()<50_000)revoked.put(hash(token),expiry);}}
 public boolean isRevoked(String token){String id=hash(token);Instant expiry=revoked.get(id);if(expiry==null)return false;if(expiry.isAfter(Instant.now()))return true;revoked.remove(id,expiry);return false;}
 private void prune(){Instant now=Instant.now();revoked.entrySet().removeIf(e->!e.getValue().isAfter(now));}
 private String hash(String token){try{return HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(token.getBytes(StandardCharsets.UTF_8)));}catch(NoSuchAlgorithmException e){throw new IllegalStateException(e);}}
}
