package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.UserService;
import com.example.demo.util.JwtUtil;
import com.fasterxml.jackson.annotation.JsonProperty;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class AuthController {

    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @PostMapping("/authenticate")
    public ResponseEntity<?> createAuthenticationToken(@RequestBody AuthenticationRequest authenticationRequest) throws Exception {

        User user = userService.authenticate(authenticationRequest.getUsername(), authenticationRequest.getPassword());
        if (user != null) {
            final String jwt = jwtUtil.generateToken(user.getUsername());
            return ResponseEntity.ok(new AuthenticationResponse(jwt, user.getUsername(), user.getRole()));
        } else {
            return ResponseEntity.status(401).body("Invalid credentials");
        }
    }

    @PostMapping("/api/logout")
    public ResponseEntity<?> logout() {
        // Since JWT is stateless, logout is handled client-side by removing the token
        return ResponseEntity.ok("Logout successful");
    }

    public static class AuthenticationRequest {
        private String username;
        private String password;

        public String getUsername() {
            return username;
        }

        public void setUsername(String username) {
            this.username = username;
        }

        public String getPassword() {
            return password;
        }

        public void setPassword(String password) {
            this.password = password;
        }
    }

    public static class AuthenticationResponse {
        @JsonProperty("jwt")
        private final String jwt;

        @JsonProperty("username")
        private final String username;

        @JsonProperty("role")
        private final String role;

        public AuthenticationResponse(String jwt, String username, String role) {
            this.jwt = jwt;
            this.username = username;
            this.role = role;
        }

        public String getJwt() {
            return jwt;
        }

        public String getUsername() {
            return username;
        }

        public String getRole() {
            return role;
        }
    }
}
