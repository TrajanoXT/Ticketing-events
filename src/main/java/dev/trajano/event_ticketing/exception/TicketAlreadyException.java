package dev.trajano.event_ticketing.exception;

public class TicketAlreadyException extends RuntimeException {
    public TicketAlreadyException(String message) {
        super(message);
    }
}
