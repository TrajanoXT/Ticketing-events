package dev.trajano.event_ticketing.dto.auth;

public record AuthResponse(Long idUser, String token, String tokenType, long expiresIn) {
}