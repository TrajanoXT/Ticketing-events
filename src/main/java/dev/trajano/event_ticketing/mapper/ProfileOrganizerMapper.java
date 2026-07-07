package dev.trajano.event_ticketing.mapper;

import dev.trajano.event_ticketing_platform.database.model.ProfileOrganizer;
import dev.trajano.event_ticketing_platform.database.model.User;
import dev.trajano.event_ticketing_platform.dto.profile_organizer.ProfileOrganizerRequest;
import dev.trajano.event_ticketing_platform.dto.profile_organizer.ProfileOrganizerResponse;
import org.springframework.stereotype.Component;

@Component
public class ProfileOrganizerMapper {

    public ProfileOrganizer toEntity(User user,ProfileOrganizerRequest request){
        return ProfileOrganizer.builder()
                .user(user)
                .registeredCompanyName(request.registeredCompanyName())
                .cnpj(request.cnpj())
                .keyPix(request.keyPix())
                .build();
    }

    public ProfileOrganizerResponse toResponse(ProfileOrganizer profile){
        return new ProfileOrganizerResponse(
                profile.getId(),
                profile.getUser().getName(),
                profile.getRegisteredCompanyName(),
                profile.getCnpj(),
                profile.getKeyPix(),
                profile.isVerified()
        );
    }
}