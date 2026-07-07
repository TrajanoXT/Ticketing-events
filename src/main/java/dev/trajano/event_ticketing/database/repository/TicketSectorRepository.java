package dev.trajano.event_ticketing.database.repository;

import dev.trajano.event_ticketing.database.model.TicketSector;
import jakarta.persistence.LockModeType;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.Optional;

public interface TicketSectorRepository extends JpaRepository<TicketSector, Long> {
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM TicketSector s WHERE s.id = :id")
    Optional<TicketSector> searchWithLockForReservation(@Param("id") Long id);

    @Lock(LockModeType.PESSIMISTIC_WRITE)
    @Query("SELECT s FROM TicketSector s WHERE s.id = :id")
    Optional<TicketSector> findByIdForUpdate(@Param("id") Long id);

    Optional<TicketSector> findByEventId(Long eventId);
}