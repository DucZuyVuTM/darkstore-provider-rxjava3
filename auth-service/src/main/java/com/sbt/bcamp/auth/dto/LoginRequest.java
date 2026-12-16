package com.sbt.bcamp.auth.dto;

public record LoginRequest(
        String username,
        String password
) {}
