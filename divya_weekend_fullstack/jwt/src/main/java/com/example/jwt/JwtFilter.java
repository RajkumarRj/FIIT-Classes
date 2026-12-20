package com.example.jwt;

import java.io.IOException;
import java.util.List;

import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import io.jsonwebtoken.Claims;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import lombok.var;

@Component
public class JwtFilter  extends  OncePerRequestFilter{

    private final Jwtutil jwtutil;

    public JwtFilter(Jwtutil jwtutil){
        this.jwtutil = jwtutil;
    }


    protected  void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain chain) throws ServletException, IOException{

        String header = request.getHeader("Authorization");

        if(header != null && header.startsWith("Bearer ")){

            try {

                String token = header.substring(7);

                Claims claims = jwtutil.getClaims(token);

                String username = claims.getSubject();

                String role = (String) claims.get("role");

                var auth = new UsernamePasswordAuthenticationToken(username, null, List.of(new SimpleGrantedAuthority("ROLE_" + role)));

                SecurityContextHolder.getContext().setAuthentication(auth);
                
            } catch (Exception e) {
                // TODO: handle exception
            }


        }
        chain.doFilter(request, response);

    }
    
}
