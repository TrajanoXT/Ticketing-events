package dev.trajano.event_ticketing.database.model;

import dev.trajano.event_ticketing.enums.StatusTicket;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

@Table(name = "tickets")
@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class Ticket {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true, updatable = false)
    private String code;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "order_id", nullable = false)
    private Order order;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "sector_id", nullable = false)
    private TicketSector sector;

    @Enumerated(EnumType.STRING)
    @Builder.Default
    private StatusTicket status = StatusTicket.RESERVED;

    @Column(nullable = false)
    private BigDecimal unitPrice;

    @Column(nullable = false)
    private String holderName;

    private String holderDocument;

    @Column(nullable = false, updatable = false)
    private LocalDateTime issuanceDateTime;

    @OneToOne(mappedBy = "ticket", cascade = CascadeType.ALL, orphanRemoval = true)
    private Checkin checkin;

    @PrePersist
    void prePersist() {
        issuanceDateTime = LocalDateTime.now();
        if (code == null) {
            code = UUID.randomUUID().toString();
        }
    }

    public boolean canTransitionTo(StatusTicket newStatus) {
        return switch (this.status) {
            case RESERVED -> newStatus == StatusTicket.PAID || newStatus == StatusTicket.EXPIRED;
            case PAID -> newStatus == StatusTicket.USED || newStatus == StatusTicket.CANCELLED;
            case USED, CANCELLED, EXPIRED -> false;
        };
    }
}