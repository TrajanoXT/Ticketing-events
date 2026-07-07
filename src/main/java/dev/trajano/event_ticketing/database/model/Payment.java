package dev.trajano.event_ticketing.database.model;

import dev.trajano.event_ticketing.enums.PaymentMethod;
import dev.trajano.event_ticketing.enums.StatusPayment;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table(name = "payments")
@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false, unique = true)
    private Order order;

    @Enumerated(EnumType.STRING)
    private PaymentMethod method;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private StatusPayment status = StatusPayment.PENDING;

    private BigDecimal amountPaid;

    private LocalDateTime paymentDateTime;

    private String transactionExternalId;
}