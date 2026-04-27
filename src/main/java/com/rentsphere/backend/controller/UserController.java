package com.rentsphere.backend.controller;

import com.rentsphere.backend.config.JwtUtil;
import com.rentsphere.backend.entity.User;
import com.rentsphere.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    @Autowired
    private JwtUtil jwtUtil;

    // REGISTER
    @PostMapping("/register")
    public User register(@RequestBody User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }

    // LOGIN
    @PostMapping("/login")
    public org.springframework.http.ResponseEntity<?> login(@RequestBody User user){

        User u = userRepository.findByEmail(user.getEmail());

        if(u != null && passwordEncoder.matches(user.getPassword(), u.getPassword())){
            String token = jwtUtil.generateToken(u.getEmail());

            Map<String, Object> response = new HashMap<>();
            response.put("token", token);
            response.put("user", u);
            return org.springframework.http.ResponseEntity.ok(response);
        }

        return org.springframework.http.ResponseEntity.status(401).body("Invalid Email or Password");
    }
}