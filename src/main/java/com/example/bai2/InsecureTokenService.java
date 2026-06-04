package com.example.bai2;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

public class InsecureTokenService {

    // Lay Secret Key tu bien moi truong
    private static final String SECRET_KEY =
            System.getenv().getOrDefault(
                    "JWT_SECRET_KEY",
                    "abcdefghijklmnopqrstuvwxyz12345678901234567890"
            );

    // Access Token ton tai 15 phut
    private static final long ACCESS_TOKEN_EXPIRATION_MINUTES = 15;

    private SecretKey getSigningKey() {

        return Keys.hmacShaKeyFor(
                SECRET_KEY.getBytes(StandardCharsets.UTF_8)
        );
    }

    public String generateAccessToken(String username) {

        Instant now = Instant.now();

        Instant expiry =
                now.plus(
                        ACCESS_TOKEN_EXPIRATION_MINUTES,
                        ChronoUnit.MINUTES
                );

        return Jwts.builder()
                .setSubject(username)
                .setIssuedAt(Date.from(now))
                .setExpiration(Date.from(expiry))
                .signWith(getSigningKey())
                .compact();
    }

    public boolean validateToken(String token) {

        try {

            Jwts.parserBuilder()
                    .setSigningKey(getSigningKey())
                    .build()
                    .parseClaimsJws(token);

            return true;

        } catch (Exception e) {

            System.out.println("Token validation failed");

            return false;
        }
    }

    public long getExpirationMinutes() {
        return ACCESS_TOKEN_EXPIRATION_MINUTES;
    }
}