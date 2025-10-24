package com.swg.external;

import org.springframework.stereotype.Component;

@Component
public class AccountClient {

    public double getBalance(String userId) {
        try {
            Thread.sleep(1200);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }
        return 88888.00;
    }
}
