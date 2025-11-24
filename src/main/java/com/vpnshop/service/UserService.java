package com.vpnshop.service;

import com.vpnshop.entity.User;
import com.vpnshop.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class UserService {
    private final UserRepository repo;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    public UserService(UserRepository repo) { this.repo = repo; }

    public User register(String email, String rawPassword) {
        if (repo.findByEmail(email).isPresent()) {
            throw new RuntimeException("Email already exists");
        }
        User u = User.builder()
                .email(email)
                .passwordHash(encoder.encode(rawPassword))
                .role("USER")
                .build();
        return repo.save(u);
    }

    public User authenticate(String email, String rawPassword) {
        var opt = repo.findByEmail(email);
        if (opt.isEmpty() || !encoder.matches(rawPassword, opt.get().getPasswordHash())) {
            throw new RuntimeException("Invalid credentials");
        }
        return opt.get();
    }

    public User findByEmail(String email) {
        return repo.findByEmail(email).orElseThrow();
    }
}
