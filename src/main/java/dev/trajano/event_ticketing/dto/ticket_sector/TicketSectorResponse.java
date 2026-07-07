package dev.trajano.event_ticketing.dto.ticket_sector;

import dev.trajano.event_ticketing_platform.enums.DiscountType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TicketSectorResponse(Long id, Long eventId, String name, BigDecimal price, Integer quantityTotal,
                                   Integer quantityAvailable, DiscountType discountType, boolean active,
                                   LocalDateTime saleStartDateTime, LocalDateTime saleEndDateTime) {
}