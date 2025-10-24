package com.swg.model;

public record LoginResponse(
        String token,
        Dashboard dashboard
) {}
