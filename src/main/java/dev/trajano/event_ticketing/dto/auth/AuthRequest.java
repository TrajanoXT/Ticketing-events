package dev.trajano.event_ticketing.dto.auth;

import jakarta.validation.constraints.*;

public record AuthRequest(@NotBlank @Email String email, @NotBlank String passHash) {
}