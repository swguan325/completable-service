package com.swg.external;

import com.swg.model.Card;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CardClient {

    public List<Card> getCreditCards(String userId) {
        try {
            Thread.sleep(1500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }

        return List.of(
                new Card("****-****-****-1234", "VISA"),
                new Card("****-****-****-5678", "Mastercard")
        );
    }
}
