package dev.trajano.event_ticketing.service;

import dev.trajano.event_ticketing.database.model.Event;
import dev.trajano.event_ticketing.database.model.User;
import dev.trajano.event_ticketing.database.repository.EventRepository;
import dev.trajano.event_ticketing.dto.event.EventRequest;
import dev.trajano.event_ticketing.dto.event.EventResponse;
import dev.trajano.event_ticketing.enums.Role;
import dev.trajano.event_ticketing.exception.BusinessException;
import dev.trajano.event_ticketing.exception.EventNotFoundException;
import dev.trajano.event_ticketing.mapper.EventMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class EventService {
    private final EventRepository eventRepository;
    private final EventMapper eventMapper;

    @Transactional
    public EventResponse createEvent(User organizer, EventRequest request) {
        if (organizer.getRoles().equals(Role.BUYER)) {
            throw new BusinessException("Invalid role");
        }
        log.info("Initiating event creation: {}", request.name());
        validateEventRequest(request);
        log.debug("Mapping event request to entity");
        Event event = eventMapper.toEntity(organizer, request);
        log.info("Persisting event for organizer: {}", organizer.getName());
        eventRepository.save(event);
        return eventMapper.toResponse(event);
    }

    public List<EventResponse> findAllEvents() {
        log.info("Finding all events");
        List<Event> events = eventRepository.findAll();
        log.info("Events successfully founds");
        return events.stream().map(eventMapper::toResponse).toList();
    }

    public EventResponse findById(Long id) {
        log.info("Finding event by id {}", id);
        Event event = eventRepository.findById(id).orElseThrow(() -> new EventNotFoundException("Event not found"));
        log.info("Event successfully found");
        return eventMapper.toResponse(event);
    }

    @Transactional
    public EventResponse updateEvent(Long eventId, EventRequest request, User organizer) {
        log.info("Updating event {}", request.name());
        validateEventUpdate(request);
        log.info("Validation in update successfully completed");
        log.info("Searching event by id {}", eventId);
        Event event = eventRepository.findById(eventId).orElseThrow(() -> new EventNotFoundException("Event not found"));
        if (!event.getOrganizer().getId().equals(organizer.getId()))
            throw new BusinessException("You don't own this event");
        eventMapper.updateEntityFromRequest(request, event);
        log.info("Event found and successfully updated.");
        return eventMapper.toResponse(eventRepository.save(event));
    }

    public void validateEventUpdate(EventRequest request) {
        LocalDateTime now = LocalDateTime.now();
        if (request.startDateTime().isBefore(now))
            throw new BusinessException("Event start time cannot be in the past");
        if (request.endDateTime().isBefore(request.startDateTime()))
            throw new BusinessException("Event end time cannot be before start time");
    }

    private void validateEventRequest(EventRequest request) {
        LocalDateTime now = LocalDateTime.now();
        if (request.startDateTime().isBefore(now))
            throw new BusinessException("Event start time cannot be in the past");
        if (request.endDateTime().isBefore(request.startDateTime()))
            throw new BusinessException("Event end time cannot be before start time");
    }
}