package dev.trajano.event_ticketing.service;

import dev.trajano.event_ticketing.database.model.Checkin;
import dev.trajano.event_ticketing.database.model.Ticket;
import dev.trajano.event_ticketing.database.model.User;
import dev.trajano.event_ticketing.database.repository.TicketRepository;
import dev.trajano.event_ticketing.dto.checkin.CheckinRequest;
import dev.trajano.event_ticketing.dto.checkin.CheckinResponse;
import dev.trajano.event_ticketing.enums.StatusTicket;
import dev.trajano.event_ticketing.exception.TicketAlreadyException;
import dev.trajano.event_ticketing.exception.TicketInvalidException;
import dev.trajano.event_ticketing.exception.TicketNotFoundException;
import dev.trajano.event_ticketing.mapper.CheckinMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CheckinService {
    private final TicketRepository ticketRepository;
    private final CheckinMapper checkinMapper;

    @Transactional
    public CheckinResponse checkIn(CheckinRequest request, User operator) {
        Ticket ticket = ticketRepository.findByCode(request.ticketCode()).orElseThrow(() -> new TicketNotFoundException("Ticket not found"));
        validateTicketForCheckin(ticket);
        Checkin checkin = Checkin.builder().ticket(ticket).entryGate(request.entryGate()).operator(operator).build();
        ticket.setCheckin(checkin);
        ticket.setStatus(StatusTicket.USED);
        ticketRepository.save(ticket);
        log.info("Checkin completed for ticket {}", ticket.getCode());
        return checkinMapper.toResponse(checkin);
    }

    private void validateTicketForCheckin(Ticket ticket) {
        if (ticket.getStatus() != StatusTicket.PAID)
            throw new TicketInvalidException("Ticket is not valid for check-in: " + ticket.getStatus());
        if (ticket.getCheckin() != null) throw new TicketAlreadyException("Ticket has already been used");
    }
}