package com.example.bai2;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import javax.crypto.SecretKey;
import java.time.Instant;
import java.time.temporal.ChronoUnit;
import java.util.Date;

@SpringBootApplication
public class Bai2Application {

    public static void main(String[] args) {

        SpringApplication.run(Bai2Application.class, args);

        InsecureTokenService service =
                new InsecureTokenService();

        // Tao token hop le
        String validToken =
                service.generateAccessToken("user1");

        System.out.println("Valid Token:");
        System.out.println(validToken);

        System.out.println(
                "Valid Token Status: "
                        + service.validateToken(validToken)
        );

        // Gia mao token bang secret key khac
        SecretKey attackerKey =
                Keys.secretKeyFor(SignatureAlgorithm.HS256);

        String forgedToken =
                Jwts.builder()
                        .setSubject("admin")
                        .setIssuedAt(new Date())
                        .setExpiration(
                                Date.from(
                                        Instant.now()
                                                .plus(15,
                                                        ChronoUnit.MINUTES)
                                )
                        )
                        .signWith(attackerKey)
                        .compact();

        System.out.println();
        System.out.println("Forged Token Status: "
                + service.validateToken(forgedToken));

        System.out.println();
        System.out.println(
                "Access Token Expiration: "
                        + service.getExpirationMinutes()
                        + " phut"
        );
    }
}