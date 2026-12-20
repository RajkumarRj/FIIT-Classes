package com.example.jwttoken;

import java.util.Date;

import javax.crypto.SecretKey;

import org.springframework.stereotype.Component;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;

@Component
public class JwtUtil {

    private final SecretKey key = Keys.hmacShaKeyFor("my-super-secret-key-for-learning-spring-security-jwt".getBytes());


    public String createToken(String username, String role){

        return Jwts.builder()
                .subject(username)
                .claim("role", role)
                .issuedAt(new Date())
                .expiration(new Date(System.currentTimeMillis() *60 *60 * 1000 ))
                .signWith(key)
                .compact();
    }


    public Claims getClaims(String token){
        return Jwts.parser().verifyWith(key).build()
                .parseSignedClaims(token).getPayload();
    }
    
}
