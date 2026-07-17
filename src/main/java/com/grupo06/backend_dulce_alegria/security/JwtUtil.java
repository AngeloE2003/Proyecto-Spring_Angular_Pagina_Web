package com.grupo06.backend_dulce_alegria.security;

import java.util.Date;
import java.util.List;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {
    private final SecretKey SECRET_KEY = Keys.secretKeyFor(SignatureAlgorithm.HS256);
    private final long EXPIRATION_TIME = 86400000;

    public String generateToken(String correo,List<String>roles){
        return Jwts.builder()
        .subject(correo)
        .claim("roles",roles)
        .issuedAt(new Date())
        .expiration(new Date(System.currentTimeMillis() + EXPIRATION_TIME))
        .signWith(SECRET_KEY)
        .compact();
    }


    public String extractCorreo(String token){
        return Jwts.parser()
        .verifyWith(SECRET_KEY).build()
        .parseSignedClaims(token)
        .getPayload()
        .getSubject();
    }

    @SuppressWarnings("unchecked")
    public List<String> extractRoles(String token){
        return Jwts.parser()
        .verifyWith(SECRET_KEY)
        .build()
        .parseSignedClaims(token)
        .getPayload()
        .get("roles",List.class);
    }

    public boolean validateToken(String token, String correo){
        return extractCorreo(token).equals(correo) && !isTokenExpired(token);
    }

    private boolean isTokenExpired(String token){
        return Jwts.parser()
        .verifyWith(SECRET_KEY)
        .build()
        .parseSignedClaims(token)
        .getPayload()
        .getExpiration().before(new Date());
    }
}