package com.sbt.bcamp.auth.dto;

public record RegisterRequest(
        String username,
        String password,
        String role
) {}
