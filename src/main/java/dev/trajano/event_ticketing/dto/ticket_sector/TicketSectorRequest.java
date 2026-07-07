package dev.trajano.event_ticketing.dto.ticket_sector;

import dev.trajano.event_ticketing_platform.enums.DiscountType;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TicketSectorRequest(@NotBlank(message = "Sector name is required") String name,
                                  @NotNull(message = "Price is required") @Positive(message = "Price must be positive") BigDecimal price,
                                  @NotNull(message = "Total quantity is required") @Positive(message = "Total quantity must be positive") Integer quantityTotal,
                                  DiscountType discountType,
                                  @NotNull(message = "Sale start date is required") LocalDateTime saleStartDateTime,
                                  @NotNull(message = "Sale end date is required") LocalDateTime saleEndDateTime) {
}