package dev.trajano.event_ticketing.exception.handler;

import java.time.Instant;

public record ErrorResponse(int status, String message, Instant timestamp) {
}