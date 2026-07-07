package dev.trajano.event_ticketing.database.model;

import jakarta.persistence.*;
import lombok.*;

@Table(name = "profile_organizer")
@Entity
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class ProfileOrganizer {
    @Id
    private Long id;

    @OneToOne
    @MapsId
    private User user;

    private String registeredCompanyName;

    private String cnpj;

    private String keyPix;

    @Builder.Default
    private boolean verified = false;
}