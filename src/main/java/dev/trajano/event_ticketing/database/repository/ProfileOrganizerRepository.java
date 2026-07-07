package dev.trajano.event_ticketing.database.repository;

import dev.trajano.event_ticketing.database.model.ProfileOrganizer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProfileOrganizerRepository extends JpaRepository<ProfileOrganizer, Long> {
}