package com.swg.repo;

import org.springframework.stereotype.Repository;

@Repository
public class UserRepo {

    public boolean verifyPassword(String userId, String plainPwd) {
        return "user123".equals(userId) && "pw123".equals(plainPwd);
    }

    public String getUsername(String userId) {

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
        if ("user123".equals(userId)) {
            return "Bruce";
        }
        throw new RuntimeException("user not found");
    }
}
