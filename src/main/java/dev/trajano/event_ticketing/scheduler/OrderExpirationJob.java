package dev.trajano.event_ticketing.scheduler;

import dev.trajano.event_ticketing.database.model.Order;
import dev.trajano.event_ticketing.database.model.Ticket;
import dev.trajano.event_ticketing.database.model.TicketSector;
import dev.trajano.event_ticketing.database.repository.OrderRepository;
import dev.trajano.event_ticketing.database.repository.TicketSectorRepository;
import dev.trajano.event_ticketing.enums.StatusOrder;
import dev.trajano.event_ticketing.enums.StatusTicket;
import dev.trajano.event_ticketing.exception.TicketSectorNotFoundException;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class OrderExpirationJob {
    private final OrderRepository orderRepository;
    private final TicketSectorRepository ticketSectorRepository;

    @Scheduled(fixedRate = 60000)
    @Transactional
    public void expireOrders() {
        List<Order> expired = orderRepository.findByStatusAndExpirationDateTimeBefore(StatusOrder.PENDING, LocalDateTime.now());

        for (Order order : expired) {
            order.setStatus(StatusOrder.EXPIRED);

            for (Ticket ticket : order.getTickets()) {
                ticket.setStatus(StatusTicket.EXPIRED);
                TicketSector sector = ticketSectorRepository.findByIdForUpdate(ticket.getSector().getId())
                        .orElseThrow(() -> new TicketSectorNotFoundException("Ticket Sector Not Found"));
                sector.setQuantityAvailable(sector.getQuantityAvailable() - 1);
            }
        }
        if (!expired.isEmpty()) {
            log.info("Expired {} orders", expired.size());
        }
    }
}