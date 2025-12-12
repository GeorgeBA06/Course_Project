package com.example.spring_app3.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import jakarta.annotation.PostConstruct;
import java.security.Key;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${app.jwt.secret:ChangeThisSecretToARealOneChangeThisSecretToARealOne}")
    private String jwtSecret;

    @Value("${app.jwt.expiration-ms:86400000}")
    private long jwtExpirationMs;

    private Key key;

    @PostConstruct
    public void init() {
        // ключ должен быть 32+ байт
        key = Keys.hmacShaKeyFor(jwtSecret.getBytes());
    }

    /** Генерация токена + добавляем роль */
    public String generateToken(String username, String role) {
        Date now = new Date();
        Date exp = new Date(now.getTime() + jwtExpirationMs);

        return Jwts.builder()
                .setSubject(username)
                .claim("role", role)
                .setIssuedAt(now)
                .setExpiration(exp)
                .signWith(key, SignatureAlgorithm.HS256)
                .compact();
    }

    /** Достаём Username */
    public String extractUsername(String token) {
        return extractAllClaims(token).getSubject();
    }

    /** Достаём роль */
    public String extractRole(String token) {
        return extractAllClaims(token).get("role", String.class);
    }

    /** Проверяем токен */
    public boolean isTokenValid(String token) {
        System.out.println("checking token validation");
        try {
            Claims claims = extractAllClaims(token);
            System.out.println(!claims.getExpiration().before(new Date()));
            return !claims.getExpiration().before(new Date());
        } catch (Exception e) {
            System.out.println(false);
            return false;
        }
    }

    /** Парсинг токена */
    private Claims extractAllClaims(String token) {
        return Jwts.parser()
                .setSigningKey(key)    // <-- Правильно для версии 0.12.2
                .build()
                .parseClaimsJws(token)
                .getBody();
    }
}
