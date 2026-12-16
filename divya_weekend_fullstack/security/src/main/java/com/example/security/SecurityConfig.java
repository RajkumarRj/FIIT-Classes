package com.example.security;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.security.provisioning.InMemoryUserDetailsManager;
import org.springframework.security.web.SecurityFilterChain;

@Configuration
@EnableWebSecurity
public class SecurityConfig {

    // method level annotation 
    // to register object return by method
    @Bean 
    public SecurityFilterChain securityFilterChain(HttpSecurity http){

        http.authorizeHttpRequests( auth -> auth 
            .requestMatchers("/students/**").hasAnyRole("user", "admin")
            .requestMatchers("/admin/**").hasRole("admin")
            .anyRequest().authenticated()
        )
        .formLogin(Customizer.withDefaults()) // browswer
        .httpBasic(Customizer.withDefaults()); // client api testing tool 


        
        return http.build();

    }

    @Bean
    public UserDetailsService userDetailsService(){

        UserDetails user = User.builder()
                            .username("divya")
                            .password(passwordEncoder().encode("12345"))
                            .roles("user")
                            .build();


        UserDetails admin = User.builder()
                            .username("sathish")
                            .password(passwordEncoder().encode("12345"))
                            .roles("admin")
                            .build();

        return new InMemoryUserDetailsManager(user, admin);
    }

    @Bean
    public PasswordEncoder passwordEncoder(){
        return new BCryptPasswordEncoder();
    }

    // jwt => spring security 
    // json web token 
    
}
