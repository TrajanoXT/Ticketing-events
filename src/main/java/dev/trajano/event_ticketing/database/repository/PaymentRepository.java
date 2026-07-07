package dev.trajano.event_ticketing.database.repository;

import dev.trajano.event_ticketing.database.model.Payment;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<Payment, Long> {
}