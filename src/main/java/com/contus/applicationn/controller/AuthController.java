package com.contus.applicationn.controller;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

// Your project imports
import com.contus.applicationn.model.User;
import com.contus.applicationn.repository.UserRepo;
import com.contus.applicationn.service.UserService;
import com.contus.applicationn.utils.JwtUtils;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@RestController
@RequiredArgsConstructor
@RequestMapping("/auth")
@Slf4j
public class AuthController {

    private final UserRepo userrepo;
    private final UserService userservice;
    private final PasswordEncoder passwordEncoder;
    private final JwtUtils jwtutils;

   
    @PostMapping("/register")
    public ResponseEntity<String> registerUser(@RequestBody Map<String, String> body) {

        String email = body.get("email");
        log.info("password from user: {}", body.get("password"));
        String password =passwordEncoder.encode(body.get("password")); 

        log.info("encoded password: {}", password);
        if (userrepo.findByEmail(email).isPresent()) {
            return new ResponseEntity<>("Email already exists", HttpStatus.CONFLICT);
        } 

        userservice.createuser(
                User.builder()
                        .email(email)
                        .password(password) // encode password
                        .build()
        );

        return new ResponseEntity<>("User registered successfully", HttpStatus.CREATED);
    }

    
    @PostMapping("/login")
    public ResponseEntity<Map<String, String>> loginUser(@RequestBody Map<String, String> body) {

        String email = body.get("email");
        String password = body.get("password");

        Optional<User> useroptional = userrepo.findByEmail(email);
        log.info("useroptional: {}", useroptional);

        if (useroptional.isEmpty()) {
            return new ResponseEntity<>(
                    Map.of("message", "User not registered"),
                    HttpStatus.NOT_FOUND
            );	
        }

        User user = useroptional.get();

        String newHash = passwordEncoder.encode("abc123");

        log.info("new hash: {}", newHash);
      

       

        
        if (!passwordEncoder.matches(password, user.getPassword())) {
        	
            return new ResponseEntity<>(
                    Map.of("message", "Invalid password"),
                    HttpStatus.UNAUTHORIZED
            );
        }

      
        String token = jwtutils.generateToken(email);

        return ResponseEntity.ok(Map.of("token", token));
    }
}