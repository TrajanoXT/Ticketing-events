package dev.trajano.event_ticketing.controller;

import dev.trajano.event_ticketing.database.model.User;
import dev.trajano.event_ticketing.dto.event.EventRequest;
import dev.trajano.event_ticketing.dto.event.EventResponse;
import dev.trajano.event_ticketing.service.EventService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events")
@RequiredArgsConstructor
public class EventController {
    private final EventService eventService;

    @PostMapping
    @PreAuthorize("hasRole('ORGANIZER')")
    public ResponseEntity<EventResponse> createEvent(@AuthenticationPrincipal User organizer, @Valid @RequestBody EventRequest request) {
        EventResponse response = eventService.createEvent(organizer, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<EventResponse>> findAllEvents() {
        return ResponseEntity.ok(eventService.findAllEvents());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EventResponse> findById(@PathVariable Long id) {
        return ResponseEntity.ok(eventService.findById(id));
    }

    @PutMapping("/{eventId}")
    @PreAuthorize("hasRole('ORGANIZER')")
    public ResponseEntity<EventResponse> updateEvent(@AuthenticationPrincipal User organizer, @PathVariable Long eventId, @Valid @RequestBody EventRequest request) {
        EventResponse response = eventService.updateEvent(eventId, request, organizer);
        return ResponseEntity.ok(response);
    }
}