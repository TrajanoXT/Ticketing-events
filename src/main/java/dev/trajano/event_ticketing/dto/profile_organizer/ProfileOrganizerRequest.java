package dev.trajano.event_ticketing.dto.profile_organizer;

import jakarta.validation.constraints.*;

public record ProfileOrganizerRequest(@NotNull Long userId, @NotBlank String registeredCompanyName,
                                      @NotBlank String cnpj, @NotBlank String keyPix) {
}