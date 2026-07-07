package dev.trajano.event_ticketing.database.model;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "check-ins")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Checkin {

    @Id
    private Long id;

    @OneToOne
    @MapsId
    @JoinColumn(name = "id")
    private Ticket ticket;

    @Column(nullable = false, updatable = false)
    private LocalDateTime dateTime;

    private String entryGate;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "operator_id")
    private User operator;

    @PrePersist
    void prePersist() {
        dateTime = LocalDateTime.now();
    }
}