package dev.trajano.event_ticketing.dto.user;

import dev.trajano.event_ticketing_platform.validation.Cpf;
import jakarta.validation.constraints.NotBlank;

public record CreateUserRequest(@NotBlank String name, @NotBlank String email, @NotBlank String passHash,
                                @NotBlank @Cpf String cpf, @NotBlank String phone) {
}