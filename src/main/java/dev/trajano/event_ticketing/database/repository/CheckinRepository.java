package dev.trajano.event_ticketing.database.repository;

import dev.trajano.event_ticketing.database.model.Checkin;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CheckinRepository extends JpaRepository<Checkin, Long> {
}