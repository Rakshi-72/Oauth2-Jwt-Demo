package com.rakshi.outh2.controllers;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class ApiController {

    @GetMapping("/")
    public String publicEndpoint() {
        return "This is the public home page. Try accessing a protected endpoint like /dashboard or /user.";
    }

    @GetMapping("/dashboard")
    public String dashboard(@AuthenticationPrincipal UserDetails userDetails) {
        return "Welcome to your dashboard, " + userDetails.getUsername() + "! This content is protected.";
    }

    @GetMapping("/user")
    public Map<String, Object> getUserInfo(@AuthenticationPrincipal UserDetails userDetails) {
        return Map.of(
            "username", userDetails.getUsername(),
            "authorities", userDetails.getAuthorities()
        );
    }
    
    // Example of a role-protected endpoint.
    // Replace the group ID with one of your actual Azure AD group Object IDs.
    @GetMapping("/admin")
    @PreAuthorize("hasAuthority('ROLE_f290b2c6-18e2-45e0-993c-b39b34336f3a')")
    public String adminEndpoint(@AuthenticationPrincipal UserDetails userDetails) {
        return "Welcome, Admin! This endpoint is only for members of a specific group. User: " + userDetails.getUsername();
    }
}