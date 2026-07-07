package dev.trajano.event_ticketing.dto.order;

import jakarta.validation.constraints.NotBlank;

public record   TicketHolderDTO(@NotBlank(message = "Holder name is required") String name, String document) {
}