package com.example.tortas_backend.util;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.function.Function;

@Component
public class JwtUtil {

    @Value("${jwt.secret:ZukarSecretKeyForJWTTokenGeneration2024MustBeAtLeast256BitsLong}")
    private String secret;

    @Value("${jwt.expiration:86400000}") // 24 horas por defecto
    private Long expiration;

    private SecretKey getSigningKey() {
        return Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8));
    }

    public String generateToken(String correo) {
        Map<String, Object> claims = new HashMap<>();
        return createToken(claims, correo);
    }

    public String generateToken(String correo, Integer rol) {
        Map<String, Object> claims = new HashMap<>();
        claims.put("rol", rol);
        return createToken(claims, correo);
    }

    private String createToken(Map<String, Object> claims, String subject) {
        Date now = new Date();
        Date expiryDate = new Date(now.getTime() + expiration);

        return Jwts.builder()
                .claims(claims)
                .subject(subject)
                .issuedAt(now)
                .expiration(expiryDate)
                .signWith(getSigningKey())
                .compact();
    }

    public String extractCorreo(String token) {
        return extractClaim(token, Claims::getSubject);
    }

    public Integer extractRol(String token) {
        Claims claims = extractAllClaims(token);
        Object rolObj = claims.get("rol");
        System.out.println("JwtUtil.extractRol(): rolObj = " + rolObj + " (tipo: " + (rolObj != null ? rolObj.getClass().getName() : "null") + ")");
        
        if (rolObj instanceof Integer) {
            System.out.println("JwtUtil.extractRol(): Rol extraído (Integer): " + rolObj);
            return (Integer) rolObj;
        } else if (rolObj instanceof Number) {
            Integer rol = ((Number) rolObj).intValue();
            System.out.println("JwtUtil.extractRol(): Rol extraído (Number): " + rol);
            return rol;
        }
        
        System.out.println("JwtUtil.extractRol(): No se encontró rol en el token, usando rol por defecto: 1");
        return 1; // Rol por defecto si no se encuentra
    }

    public Date extractExpiration(String token) {
        return extractClaim(token, Claims::getExpiration);
    }

    public <T> T extractClaim(String token, Function<Claims, T> claimsResolver) {
        final Claims claims = extractAllClaims(token);
        return claimsResolver.apply(claims);
    }

    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .verifyWith(getSigningKey())
                .build()
                .parseSignedClaims(token)
                .getPayload();
    }

    public Boolean isTokenExpired(String token) {
        return extractExpiration(token).before(new Date());
    }

    public Boolean validateToken(String token, String correo) {
        final String tokenCorreo = extractCorreo(token);
        return (tokenCorreo.equals(correo) && !isTokenExpired(token));
    }
}

