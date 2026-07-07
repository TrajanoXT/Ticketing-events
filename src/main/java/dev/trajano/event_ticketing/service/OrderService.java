package dev.trajano.event_ticketing.service;

import dev.trajano.event_ticketing.database.model.Order;
import dev.trajano.event_ticketing.database.model.Ticket;
import dev.trajano.event_ticketing.database.model.TicketSector;
import dev.trajano.event_ticketing.database.model.User;
import dev.trajano.event_ticketing.database.repository.OrderRepository;
import dev.trajano.event_ticketing.database.repository.TicketSectorRepository;
import dev.trajano.event_ticketing.dto.order.OrderItemRequest;
import dev.trajano.event_ticketing.dto.order.OrderRequest;
import dev.trajano.event_ticketing.dto.order.OrderResponse;
import dev.trajano.event_ticketing.dto.order.TicketHolderDTO;
import dev.trajano.event_ticketing.exception.BusinessException;
import dev.trajano.event_ticketing.exception.TicketSectorNotFoundException;
import dev.trajano.event_ticketing.mapper.OrderMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final TicketSectorRepository sectorRepository;
    private final OrderMapper orderMapper;

    @Transactional
    public OrderResponse createOrder(User buyer, OrderRequest request) {
        log.info("Creating order for buyer {}", buyer.getId());
        List<OrderItemRequest> sortedItems = request.items().stream().sorted(Comparator.comparing(OrderItemRequest::sectorId)).toList();
        Order order = Order.builder().buyer(buyer).build();
        List<Ticket> tickets = new ArrayList<>();
        BigDecimal totalAmount = BigDecimal.ZERO;
        for (OrderItemRequest item : sortedItems) {
            TicketSector sector = sectorRepository.findByIdForUpdate(item.sectorId()).orElseThrow(() -> new TicketSectorNotFoundException("Sector not found: " + item.sectorId()));
            validateSectorAvailability(sector, item.quantity());
            sector.setQuantityAvailable(sector.getQuantityAvailable() - item.quantity());
            sectorRepository.save(sector);
            for (TicketHolderDTO holder : item.holders()) {
                Ticket ticket = Ticket.builder().order(order).sector(sector).unitPrice(sector.getPrice()).holderName(holder.name()).holderDocument(holder.document()).build();
                tickets.add(ticket);
                totalAmount = totalAmount.add(sector.getPrice());
            }
        }
        order.setTickets(tickets);
        order.setTotalAmount(totalAmount);
        Order savedOrder = orderRepository.save(order);
        log.info("Order {} created with {} tickets", savedOrder.getId(), tickets.size());
        return orderMapper.toResponse(savedOrder);
    }
    //
    private void validateSectorAvailability(TicketSector sector, int quantity) {
        if (!sector.isActive())
            throw new TicketSectorNotFoundException("Sector is not active for sale: "+sector.getName());

        LocalDateTime now = LocalDateTime.now();
        if (now.isBefore(sector.getSaleStartDateTime()) || now.isAfter(sector.getSaleEndDateTime()))
            throw new BusinessException("Sector is outside sale period: "+sector.getName());

        if (sector.getQuantityAvailable() < quantity)
            throw new BusinessException("Insufficient availability for sector: "+sector.getName());
    }
}