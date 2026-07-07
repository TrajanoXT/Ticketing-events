package dev.trajano.event_ticketing.database.model;

import dev.trajano.event_ticketing.enums.StatusOrder;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "orders")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "buyer_id", nullable = false)
    private User buyer;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private StatusOrder status = StatusOrder.PENDING;

    private BigDecimal totalAmount;

    @Column(nullable = false, updatable = false)
    private LocalDateTime createdDateTime;

    private LocalDateTime expirationDateTime;

    @OneToMany(mappedBy = "order", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Ticket> tickets = new ArrayList<>();

    @PrePersist
    void prePersist() {
        createdDateTime = LocalDateTime.now();
        expirationDateTime = createdDateTime.plusMinutes(15);
    }
}