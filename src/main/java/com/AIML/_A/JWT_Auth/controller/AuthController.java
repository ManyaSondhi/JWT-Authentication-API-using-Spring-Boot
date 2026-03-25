package com.AIML._A.JWT_Auth.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

// ✅ Added missing import for AuthService
import com.AIML._A.JWT_Auth.service.AuthService;

@RestController  // ✅ Fixed: was __RestController__
@RequestMapping("/api")
public class AuthController {

    @Autowired
    AuthService service;

    @PostMapping("/login")
    public String login(@RequestParam String username,
                        @RequestParam String password) {
        System.out.println("Login API Hit");
        return service.login(username, password);
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello! JWT Authentication Successful";
    }
    // ✅ Removed extra stray closing brace that was here
}
