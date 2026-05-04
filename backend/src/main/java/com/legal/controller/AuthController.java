package com.legal.controller;

import com.legal.model.User;
import com.legal.service.UserService;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@RestController
@RequestMapping("/auth")
@CrossOrigin("*")
public class AuthController {

    private final UserService service;

    public AuthController(UserService service) {
        this.service = service;
    }

    // REGISTER
    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.register(user);
    }

    // LOGIN
    @PostMapping("/login")
    public Object login(@RequestBody User user) {
        Optional<User> result = service.login(user.getEmail(), user.getPassword());

        if (result.isPresent()) {
            return result.get();
        } else {
            return "Invalid Credentials";
        }
    }
}