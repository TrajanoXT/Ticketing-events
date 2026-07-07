package dev.trajano.event_ticketing.dto.checkin;

import java.time.LocalDateTime;

public record CheckinResponse(Long ticketId, String holderName, String sectorName,
                              LocalDateTime checkinDateTime,
                              String entryGate) {
}