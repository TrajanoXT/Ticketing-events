package dev.trajano.event_ticketing.controller;

import dev.trajano.event_ticketing.dto.payment.PaymentRequest;
import dev.trajano.event_ticketing.dto.payment.PaymentResponse;
import dev.trajano.event_ticketing.service.PaymentService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders/{orderId}/payment")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping
    public ResponseEntity<PaymentResponse> processPayment(@PathVariable Long orderId, @Valid @RequestBody PaymentRequest request) {
        PaymentResponse response = paymentService.processPayment(orderId, request);
        return ResponseEntity.ok(response);
    }
}