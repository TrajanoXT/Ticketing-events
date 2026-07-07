package dev.trajano.event_ticketing.mapper;

import dev.trajano.event_ticketing_platform.database.model.Order;
import dev.trajano.event_ticketing_platform.database.model.Payment;
import dev.trajano.event_ticketing_platform.dto.payment.PaymentRequest;
import dev.trajano.event_ticketing_platform.dto.payment.PaymentResponse;
import org.mapstruct.Mapper;
import org.mapstruct.Mapping;

@Mapper(componentModel = "spring")
public interface PaymentMapper {
    @Mapping(target = "id", ignore = true)
    @Mapping(target = "order", source = "order")
    @Mapping(target = "method", source = "request.method")
    @Mapping(target = "status", ignore = true)
    @Mapping(target = "amountPaid", ignore = true)
    @Mapping(target = "paymentDateTime", ignore = true)
    @Mapping(target = "transactionExternalId", ignore = true)
    Payment toEntity(Order order, PaymentRequest request);

    @Mapping(target = "orderId", source = "order.id")
    PaymentResponse toResponse(Payment payment);
}