package com.wealth.common.api;

public record TokenResponse(String token, long expiresIn, String username, String role) {
}
