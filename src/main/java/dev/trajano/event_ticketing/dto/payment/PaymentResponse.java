package dev.trajano.event_ticketing.dto.payment;

import dev.trajano.event_ticketing_platform.enums.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentResponse(Long id, Long orderId, PaymentMethod method, StatusPayment status, BigDecimal amountPaid,
                              LocalDateTime paymentDateTime, String transactionExternalId) {
}