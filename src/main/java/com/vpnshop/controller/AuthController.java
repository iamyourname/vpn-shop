package com.vpnshop.controller;

import com.vpnshop.dto.AuthRequest;
import com.vpnshop.dto.AuthResponse;
import com.vpnshop.entity.User;
import com.vpnshop.security.JwtUtil;
import com.vpnshop.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final UserService userService;
    private final JwtUtil jwt;

    public AuthController(UserService userService, JwtUtil jwt) {
        this.userService = userService;
        this.jwt = jwt;
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody AuthRequest req) {
        User u = userService.register(req.email(), req.password());
        String token = jwt.generateToken(u.getEmail());
        return ResponseEntity.ok(new AuthResponse(token));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody AuthRequest req) {
        User u = userService.authenticate(req.email(), req.password());
        String token = jwt.generateToken(u.getEmail());
        return ResponseEntity.ok(new AuthResponse(token));
    }
}
