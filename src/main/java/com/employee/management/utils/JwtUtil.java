package com.employee.management.utils;

import com.employee.management.entity.UserEntity;
import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.util.Date;

@Component
public class JwtUtil {

    @Value("${jwt.secretKey}")
    private String secretKey;

    private SecretKey createSecretKey() {
        return Keys.hmacShaKeyFor(secretKey.getBytes(StandardCharsets.UTF_8));
    }

    public String generateJwtToken(UserEntity user) {
        return Jwts.builder()
                .subject(user.getUsername())
                .claim("UserId", user.getUserId().toString())
                .signWith(createSecretKey())
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() + 1000 * 60 * 10))   // expire after 10mins
                .compact();
    }

    public String verifyToken(String token) {
        Claims claims = Jwts
                .parser()
                .verifyWith(createSecretKey())
                .build().parseSignedClaims(token)
                .getPayload();

        return claims.getSubject();
    }


}
