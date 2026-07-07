package dev.trajano.event_ticketing.database.repository;

import dev.trajano.event_ticketing.database.model.Ticket;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface TicketRepository extends JpaRepository<Ticket, Long> {
    Optional<Ticket> findByCode(String id);
}