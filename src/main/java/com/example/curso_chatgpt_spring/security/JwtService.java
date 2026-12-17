package com.example.curso_chatgpt_spring.security;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;

@Service
public class JwtService {
    private final SecretKey key;
    public JwtService(@Value("${jwt.secret}") String secret){
        byte[] bytes = Decoders.BASE64.decode(secret);
        this.key = Keys.hmacShaKeyFor(bytes);
    }

    public String generateAccessToken(String email) {
        return this.generateToken(email, "ACCESS", 1000L * 60 * 15);
    }

    public String generateRefreshToken(String email) {
        return this.generateToken(email, "REFRESH", 1000L * 60 * 60 * 24 * 7);
    }

    public String generateToken(String email, String type, Long expiration) {
        Date now = new Date();
        return Jwts.builder()
                .subject(email)
                .issuedAt(now)
                .expiration(new Date(now.getTime() + expiration))
                .claim("type", type)
                .signWith(key, Jwts.SIG.HS256)
                .compact();
    }

    public Claims extractClaims(String token) {
        return Jwts.parser().verifyWith(this.key).build().parseSignedClaims(token).getPayload();
    }

    public String extractUsername(String token) {
        return this.extractClaims(token).getSubject();
    }

    public String extractTokenType(String token){
        return this.extractClaims(token).get("type", String.class);
    }

    public boolean isAcessTokenValid(String token) {
        try {
            return "ACCESS".equalsIgnoreCase(this.extractTokenType(token));
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isRefreshTokenValid(String token) {
        try {
            return "REFRESH".equalsIgnoreCase(this.extractTokenType(token));
        } catch (Exception e) {
            return false;
        }
    }

}
