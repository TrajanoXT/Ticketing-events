package dev.trajano.event_ticketing.dto.order;

import jakarta.validation.*;
import jakarta.validation.constraints.NotEmpty;
import java.util.*;

public record OrderRequest(
        @NotEmpty(message = "Order must have at  least one item") List<@Valid OrderItemRequest> items) {
}