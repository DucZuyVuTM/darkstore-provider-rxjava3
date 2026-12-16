package com.sbt.bcamp.auth.dto;

public record TokenResponse(
        String accessToken,
        String refreshToken
) {}
