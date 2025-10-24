package com.swg.service;

import com.swg.repo.UserRepo;
import org.springframework.stereotype.Service;

@Service
public class AuthService {

    private final UserRepo userRepo;

    public AuthService(UserRepo userRepo) {
        this.userRepo = userRepo;
    }

    public String login(String userId, String password) {
        boolean ok = userRepo.verifyPassword(userId, password);
        if (!ok) {
            throw new RuntimeException("invalid credentials");
        }
        return "token-" + userId + "-" + System.nanoTime();
    }
}
