package dev.trajano.event_ticketing.dto.order;

import dev.trajano.event_ticketing_platform.enums.StatusOrder;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

public record OrderResponse(Long id, StatusOrder status, BigDecimal totalAmount, LocalDateTime createdDateTime,
                            LocalDateTime expirationDateTime, List<TicketResponse> tickets) {
}