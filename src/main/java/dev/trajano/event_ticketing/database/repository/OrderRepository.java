package dev.trajano.event_ticketing.database.repository;

import dev.trajano.event_ticketing.database.model.Order;
import dev.trajano.event_ticketing.enums.StatusOrder;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByStatusAndExpirationDateTimeBefore(StatusOrder status, LocalDateTime date);
}