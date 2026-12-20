package com.example.jwttoken;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class AuthController {
    
    private JwtUtil jwtUtil;
    private UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    
    public AuthController(JwtUtil jwtUtil, UserRepository userRepository, PasswordEncoder passwordEncoder){
        this.jwtUtil  = jwtUtil;
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }


    @PostMapping("/auth/register")
    public String register(@RequestBody  Map<String, String> body){
        String username = body.get("username");
        String password = body.get("password");


        User user = new User();

        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password));

        user.setRole("USER");

        userRepository.save(user);

        return "Registered successfully";

    }


    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body){

        String username = body.get("username");
        String password = body.get("password");

       Optional<User> found = userRepository.findByUsername(username);


       if(found.isEmpty()  || !passwordEncoder.matches(password, found.get().getPassword())){
        return ResponseEntity.status(401).body("Wrong password or username");
       }

       String token = jwtUtil.createToken(username, found.get().getRole());

       return ResponseEntity.ok(Map.of("token", token));



    }


    @GetMapping("/hello")
    public String hello(Authentication auth){
            return "hello" + auth.getName();
    }
}
