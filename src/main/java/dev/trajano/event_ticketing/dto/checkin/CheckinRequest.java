package dev.trajano.event_ticketing.dto.checkin;

import jakarta.validation.constraints.*;

public record CheckinRequest(@NotBlank(message = "Ticket code is required") String ticketCode, String entryGate) {
}