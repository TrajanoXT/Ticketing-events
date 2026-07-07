package dev.trajano.event_ticketing.dto.event;

import jakarta.validation.constraints.*;

import java.time.LocalDateTime;

public record EventRequest(@NotBlank String name, @NotBlank String description, @NotBlank String local,
                           @NotNull @Future LocalDateTime startDateTime, @NotNull LocalDateTime endDateTime,
                           @NotNull @Positive Integer capacityTotal) {
}