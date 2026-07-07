package dev.trajano.event_ticketing.dto.order;

import dev.trajano.event_ticketing_platform.enums.StatusTicket;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record TicketResponse(Long id, String code, Long sectorId, String sectorName, StatusTicket status,
                             BigDecimal unitPrice, String holderName, LocalDateTime issuanceDateTime) {
}