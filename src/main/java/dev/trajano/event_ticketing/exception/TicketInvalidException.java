package dev.trajano.event_ticketing.exception;

public class TicketInvalidException extends RuntimeException {
    public TicketInvalidException(String message) {
        super(message);
    }
}
