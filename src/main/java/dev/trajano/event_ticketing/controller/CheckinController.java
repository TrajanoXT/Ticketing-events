package dev.trajano.event_ticketing.controller;

import dev.trajano.event_ticketing.database.model.User;
import dev.trajano.event_ticketing.dto.checkin.CheckinRequest;
import dev.trajano.event_ticketing.dto.checkin.CheckinResponse;
import dev.trajano.event_ticketing.service.CheckinService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/checkin")
@RequiredArgsConstructor
public class CheckinController {

    private final CheckinService checkinService;

    @PostMapping
    @PreAuthorize("hasRole('ORGANIZER')")
    public ResponseEntity<CheckinResponse> checkIn(@AuthenticationPrincipal User operator, @Valid @RequestBody CheckinRequest request) {
        CheckinResponse response = checkinService.checkIn(request, operator);
        return ResponseEntity.ok(response);
    }
}