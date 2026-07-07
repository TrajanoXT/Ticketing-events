package dev.trajano.event_ticketing.service;

import dev.trajano.event_ticketing.database.model.ProfileOrganizer;
import dev.trajano.event_ticketing.database.model.User;
import dev.trajano.event_ticketing.database.repository.ProfileOrganizerRepository;
import dev.trajano.event_ticketing.database.repository.UserRepository;
import dev.trajano.event_ticketing.dto.profile_organizer.ProfileOrganizerRequest;
import dev.trajano.event_ticketing.dto.profile_organizer.ProfileOrganizerResponse;
import dev.trajano.event_ticketing.exception.UserNotFoundException;
import dev.trajano.event_ticketing.mapper.ProfileOrganizerMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
public class ProfileOrganizerService {
    private final ProfileOrganizerRepository profileOrganizerRepository;
    private final UserRepository userRepository;
    private final ProfileOrganizerMapper profileOrganizerMapper;

    public ProfileOrganizerResponse createProfileOrganizer(User organizer, ProfileOrganizerRequest request) {
        ProfileOrganizer profile = profileOrganizerMapper.toEntity(organizer, request);

        User user = userRepository.findById(request.userId()).orElseThrow(() -> new UserNotFoundException("User not found"));
        profile.setUser(user);
        profileOrganizerRepository.save(profile);
        return profileOrganizerMapper.toResponse(profile);
    }

    public ProfileOrganizerResponse findById(Long id) {
        ProfileOrganizer profileOrganizer = profileOrganizerRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User not found"));
        return profileOrganizerMapper.toResponse(profileOrganizer);
    }

    public ProfileOrganizerResponse updateProfileOrganizer(User organizer, ProfileOrganizerRequest request) {
        ProfileOrganizer profile = profileOrganizerMapper.toEntity(organizer, request);
        profile.setUser(userRepository.findById(request.userId()).orElseThrow(() -> new UserNotFoundException("User not found")));
        profileOrganizerRepository.save(profile);
        return profileOrganizerMapper.toResponse(profile);
    }
}