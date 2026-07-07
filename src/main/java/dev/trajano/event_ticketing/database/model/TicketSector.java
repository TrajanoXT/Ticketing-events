package dev.trajano.event_ticketing.database.model;

import dev.trajano.event_ticketing.enums.DiscountType;
import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Table(name = "ticket_sectors")
@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class TicketSector {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "event_id", nullable = false)
    private Event event;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private BigDecimal price;

    @Column(nullable = false)
    private Integer quantityTotal;

    @Column(nullable = false)
    private Integer quantityAvailable;

    @Enumerated(EnumType.STRING)
    private DiscountType discountType;

    private Integer batchNumber;

    @Builder.Default
    private boolean active = true;

    private LocalDateTime saleStartDateTime;

    private LocalDateTime saleEndDateTime;

    @Version
    private Long version;
}