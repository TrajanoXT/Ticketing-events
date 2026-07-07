package dev.trajano.event_ticketing.service;

import dev.trajano.event_ticketing.database.model.Order;
import dev.trajano.event_ticketing.database.model.Payment;
import dev.trajano.event_ticketing.database.repository.OrderRepository;
import dev.trajano.event_ticketing.database.repository.PaymentRepository;
import dev.trajano.event_ticketing.dto.payment.PaymentRequest;
import dev.trajano.event_ticketing.dto.payment.PaymentResponse;
import dev.trajano.event_ticketing.enums.StatusOrder;
import dev.trajano.event_ticketing.enums.StatusPayment;
import dev.trajano.event_ticketing.enums.StatusTicket;
import dev.trajano.event_ticketing.exception.BusinessException;
import dev.trajano.event_ticketing.exception.OrderNotFoundException;
import dev.trajano.event_ticketing.mapper.PaymentMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class PaymentService {

    private final OrderRepository orderRepository;
    private final PaymentRepository paymentRepository;
    private final PaymentMapper paymentMapper;

    @Transactional
    public PaymentResponse processPayment(Long orderId, PaymentRequest request) {
        Order order = orderRepository.findById(orderId).orElseThrow(() -> new OrderNotFoundException("Order not found: " + orderId));
        validateOrderForPayment(order);
        Payment payment = Payment.builder().order(order).method(request.method()).status(StatusPayment.APPROVED).amountPaid(order.getTotalAmount()).paymentDateTime(LocalDateTime.now()).transactionExternalId(UUID.randomUUID().toString()).build();
        paymentRepository.save(payment);
        order.setStatus(StatusOrder.PAID);
        order.getTickets().forEach(ticket -> ticket.setStatus(StatusTicket.PAID));
        log.info("Payment approved for order {}", orderId);
        return paymentMapper.toResponse(payment);
    }

    private void validateOrderForPayment(Order order) {
        if (order.getStatus() != StatusOrder.PENDING)
            throw new BusinessException("Order is not pending payment: " + order.getId());

        if (LocalDateTime.now().isAfter(order.getExpirationDateTime()))
            throw new BusinessException("Order has expired: " + order.getId());
    }
}