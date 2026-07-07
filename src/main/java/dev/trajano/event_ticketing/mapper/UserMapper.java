package dev.trajano.event_ticketing.mapper;

import dev.trajano.event_ticketing_platform.database.model.User;
import dev.trajano.event_ticketing_platform.dto.user.CreateUserRequest;
import dev.trajano.event_ticketing_platform.dto.user.UserResponse;
import dev.trajano.event_ticketing_platform.enums.Role;
import org.springframework.stereotype.Component;

import java.util.Set;

@Component
public class UserMapper {

    public User toEntity(CreateUserRequest request){
        return User.builder()
                .name(request.name())
                .email(request.email())
                .cpf(request.cpf())
                .phone(request.phone())
                .roles(Set.of(Role.BUYER))
                .emailVerified(false)
                .active(true)
                .build();
    }

    public UserResponse toResponse(User user){
        return new UserResponse(
                user.getId(),
                user.getName()
        );
    }
}