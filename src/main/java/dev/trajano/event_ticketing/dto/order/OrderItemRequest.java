package dev.trajano.event_ticketing.dto.order;

import jakarta.validation.Valid;
import jakarta.validation.constraints.AssertTrue;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record OrderItemRequest(@NotNull(message = "Sector id is required") Long sectorId,
                               @NotNull @Min(1) Integer quantity, @NotEmpty List<@Valid TicketHolderDTO> holders) {
    @AssertTrue(message = "Number of holders must match quantity")
    public boolean isHoldersConsistent() {
        return holders != null && quantity != null && holders.size() == quantity;
    }
}