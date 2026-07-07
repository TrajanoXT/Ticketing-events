package dev.trajano.event_ticketing.controller;

import dev.trajano.event_ticketing.database.model.User;
import dev.trajano.event_ticketing.dto.ticket_sector.TicketSectorRequest;
import dev.trajano.event_ticketing.dto.ticket_sector.TicketSectorResponse;
import dev.trajano.event_ticketing.service.TicketSectorService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/events/{eventId}/sectors")
@RequiredArgsConstructor
public class TicketSectorController {
    private final TicketSectorService ticketSectorService;

    @PostMapping
    @PreAuthorize("hasRole('ORGANIZER')")
    public ResponseEntity<TicketSectorResponse> createSector(@AuthenticationPrincipal User organizer, @PathVariable Long eventId, @Valid @RequestBody TicketSectorRequest request) {
        TicketSectorResponse response = ticketSectorService.createSector(eventId, request, organizer);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

    @GetMapping
    public ResponseEntity<List<TicketSectorResponse>> findByEvent(@PathVariable Long eventId) {
        return ResponseEntity.ok(ticketSectorService.findByEvent(eventId));
    }
}