package com.rentsphere.backend.controller;

import com.rentsphere.backend.entity.User;
import com.rentsphere.backend.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/users")
@CrossOrigin
public class UserController {

    @Autowired
    private UserRepository userRepository;

    // REGISTER
    @PostMapping("/register")
    public User register(@RequestBody User user){
        return userRepository.save(user);
    }

    // LOGIN
    @PostMapping("/login")
    public User login(@RequestBody User user){

        User u = userRepository.findByEmailAndPassword(
                user.getEmail(),
                user.getPassword()
        );

        return u; // 🔥 pura object return (id + role)
    }
}