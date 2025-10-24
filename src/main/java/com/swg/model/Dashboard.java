package com.swg.model;

import java.util.List;

public record Dashboard(
        String username,
        double balance,
        List<Card> cards
) {}
