package com.example.jwt;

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

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final Jwtutil jwtutil;

    public AuthController(UserRepository userRepository, PasswordEncoder passwordEncoder, Jwtutil jwtutil){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtutil= jwtutil;
    }


    @PostMapping("/auth/register")
    public ResponseEntity<String> register(@RequestBody  Map<String,String> body){
        

        String username = body.get("username");
        String password = body.get("password");

        if (userRepository.findByUsername(username).isPresent()) {
            return ResponseEntity.badRequest().body("Username already exists");
        }

        User user = new User();
        user.setUsername(username);
        user.setPassword(passwordEncoder.encode(password)); 
        user.setRole("USER");
        userRepository.save(user);

        return ResponseEntity.ok("User registered");

    }


    @PostMapping("/auth/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        String username = body.get("username");
        String password = body.get("password");

        Optional<User> found = userRepository.findByUsername(username);

        if (found.isEmpty() || !passwordEncoder.matches(password, found.get().getPassword())) {
            return ResponseEntity.status(401).body("Wrong username or password");
        }

        String token = jwtutil.createToken(username, found.get().getRole());
        return ResponseEntity.ok(Map.of("token", token));
    }

  
    @GetMapping("/hello")
    public String hello(Authentication auth) {
        return "Hello " + auth.getName() + ", your token works!";
    }

    @GetMapping("/admin/dashboard")
    public String admin() {
        return "Welcome admin!";
    }
    
}
