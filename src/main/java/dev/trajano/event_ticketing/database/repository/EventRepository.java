package dev.trajano.event_ticketing.database.repository;

import dev.trajano.event_ticketing.database.model.Event;
import org.springframework.data.jpa.repository.JpaRepository;

public interface EventRepository extends JpaRepository<Event, Long> {
}