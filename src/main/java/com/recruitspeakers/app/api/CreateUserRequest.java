package com.recruitspeakers.app.api;

public record CreateUserRequest(
        String name,
        String email,
        String role,
        String bio
) {}