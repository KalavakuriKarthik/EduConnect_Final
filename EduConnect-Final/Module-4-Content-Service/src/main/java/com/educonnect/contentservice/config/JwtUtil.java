package com.educonnect.contentservice.config;
import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.function.Function;
@Component @Slf4j
public class JwtUtil {
    @Value("${jwt.secret}") private String secret;
    private SecretKey getSigningKey() {
        byte[] keyBytes = secret.getBytes(StandardCharsets.UTF_8);
        byte[] paddedKey = new byte[32];
        System.arraycopy(keyBytes, 0, paddedKey, 0, Math.min(keyBytes.length, paddedKey.length));
        return Keys.hmacShaKeyFor(paddedKey);
    }
    public String extractEmail(String token) { return extractClaim(token, Claims::getSubject); }
    public String extractRole(String token) { return extractClaim(token, c -> c.get("role", String.class)); }
    public <T> T extractClaim(String token, Function<Claims, T> r) {
        return r.apply(Jwts.parser().verifyWith(getSigningKey()).build().parseSignedClaims(token).getPayload());
    }
    public Boolean isTokenExpired(String token) { return extractClaim(token, Claims::getExpiration).before(new Date()); }
    public Boolean validateToken(String token) {
        try { return !isTokenExpired(token); }
        catch (JwtException | IllegalArgumentException e) { log.error("Invalid JWT: {}", e.getMessage()); return false; }
    }
}
