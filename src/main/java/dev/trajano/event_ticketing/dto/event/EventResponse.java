package dev.trajano.event_ticketing.dto.event;

import dev.trajano.event_ticketing_platform.dto.ticket_sector.TicketSectorResponse;
import dev.trajano.event_ticketing_platform.enums.StatusEvent;

import java.time.LocalDateTime;
import java.util.List;

public record EventResponse(Long id, String name, String description, String local, LocalDateTime startDateTime,
                            LocalDateTime endDateTime, StatusEvent status, String organizer, Integer capacityTotal,
                            List<TicketSectorResponse> sectors, LocalDateTime dateCreated) {
}