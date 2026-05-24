package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.demo.entity.AuthRequest;
import com.example.demo.security.JwtUtil;

@RestController
@RequestMapping("/auth")
public class AuthController
{
    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/login")
    public String login(@RequestBody AuthRequest request)
    {
        // Simple hardcoded login
        if(request.getUsername().equals("admin")
                && request.getPassword().equals("admin123"))
        {
            return jwtUtil.generateToken(request.getUsername());
        }

        return "Invalid Username or Password";
    }
}