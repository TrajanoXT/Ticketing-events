package dev.trajano.event_ticketing.dto.profile_organizer;

public record ProfileOrganizerResponse(Long id, String userName, String registeredCompanyName, String cnpj,
                                       String keyPix, boolean verified) {
}