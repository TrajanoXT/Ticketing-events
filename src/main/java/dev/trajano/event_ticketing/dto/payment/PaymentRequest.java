package dev.trajano.event_ticketing.dto.payment;

import dev.trajano.event_ticketing.enums.PaymentMethod;
import jakarta.validation.constraints.*;

public record PaymentRequest(@NotNull PaymentMethod method) {
}