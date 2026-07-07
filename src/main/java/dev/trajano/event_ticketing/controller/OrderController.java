package dev.trajano.event_ticketing.controller;

import dev.trajano.event_ticketing.database.model.User;
import dev.trajano.event_ticketing.dto.order.OrderRequest;
import dev.trajano.event_ticketing.dto.order.OrderResponse;
import dev.trajano.event_ticketing.service.OrderService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(@AuthenticationPrincipal User buyer, @Valid @RequestBody OrderRequest request) {
        OrderResponse response = orderService.createOrder(buyer, request);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
}