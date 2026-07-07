package dev.trajano.event_ticketing.service;

import dev.trajano.event_ticketing.database.model.Event;
import dev.trajano.event_ticketing.database.model.TicketSector;
import dev.trajano.event_ticketing.database.model.User;
import dev.trajano.event_ticketing.database.repository.EventRepository;
import dev.trajano.event_ticketing.database.repository.TicketSectorRepository;
import dev.trajano.event_ticketing.dto.ticket_sector.TicketSectorRequest;
import dev.trajano.event_ticketing.dto.ticket_sector.TicketSectorResponse;
import dev.trajano.event_ticketing.exception.BusinessException;
import dev.trajano.event_ticketing.exception.EventNotFoundException;
import dev.trajano.event_ticketing.mapper.TicketSectorMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class TicketSectorService {
    private final TicketSectorRepository ticketSectorRepository;
    private final EventRepository eventRepository;
    private final TicketSectorMapper ticketSectorMapper;

    @Transactional
    public TicketSectorResponse createSector(Long eventId, TicketSectorRequest request, User organizer) {
        log.info("Creating sector for event {}", eventId);
        Event event = eventRepository.findById(eventId).orElseThrow(() -> new EventNotFoundException("Event not found"));
        if (!event.getOrganizer().getId().equals(organizer.getId()))
            throw new BusinessException("You don't own this event");
        validateSectorRequest(request);
        TicketSector sector = ticketSectorMapper.toEntity(event, request);
        sector.setQuantityAvailable(request.quantityTotal());
        sector.setSaleStartDateTime(request.saleStartDateTime());
        sector.setSaleEndDateTime(request.saleEndDateTime());
        ticketSectorRepository.save(sector);
        return ticketSectorMapper.toResponse(sector);
    }

    public List<TicketSectorResponse> findByEvent(Long eventId) {
        return ticketSectorRepository.findByEventId(eventId).stream().map(ticketSectorMapper::toResponse).toList();
    }

    private void validateSectorRequest(TicketSectorRequest request) {
        if (request.saleStartDateTime().isAfter(request.saleEndDateTime()))
            throw new BusinessException("Invalid saleStart and saleEnd date");

        if (request.quantityTotal() <= 0)
            throw new BusinessException("Invalid total quantity");
    }
}