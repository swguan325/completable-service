package com.swg.model;

public record LoginRequest(
        String userId,
        String password
) {}
