package com.gqt.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import jakarta.servlet.http.HttpSession;
import com.gqt.model.User;
import com.gqt.service.UserService;

@RestController
@RequestMapping("/auth")
public class AuthController {

    @Autowired
    private UserService service;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return service.register(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user, HttpSession session) {

        User validUser = service.login(user.getEmail(), user.getPassword());

        if (validUser != null) {
            session.setAttribute("user", validUser);
            return "Login Successful";
        } else {
            return "Invalid Credentials";
        }
    }
}