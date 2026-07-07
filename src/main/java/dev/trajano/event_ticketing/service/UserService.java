package dev.trajano.event_ticketing.service;

import dev.trajano.event_ticketing.config.JwtService;
import dev.trajano.event_ticketing.database.model.User;
import dev.trajano.event_ticketing.database.repository.UserRepository;
import dev.trajano.event_ticketing.dto.auth.AuthRequest;
import dev.trajano.event_ticketing.dto.auth.AuthResponse;
import dev.trajano.event_ticketing.dto.user.CreateUserRequest;
import dev.trajano.event_ticketing.dto.user.UserResponse;
import dev.trajano.event_ticketing.enums.Role;
import dev.trajano.event_ticketing.exception.BusinessException;
import dev.trajano.event_ticketing.exception.EmailAlreadyExistsException;
import dev.trajano.event_ticketing.exception.PassLengthException;
import dev.trajano.event_ticketing.exception.UserNotFoundException;
import dev.trajano.event_ticketing.mapper.UserMapper;
import dev.trajano.event_ticketing.service.auth.LoginAttemptService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Set;

@Service
@RequiredArgsConstructor
@Slf4j
public class UserService {
    private final UserMapper userMapper;
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final LoginAttemptService loginAttemptService;

    public UserResponse createUser(CreateUserRequest request) {
        log.info("starting validations");
        if (userRepository.existsByEmail(request.email())) {
            log.info("Email already exists");
            throw new EmailAlreadyExistsException("Email already exists");
        }
        if (request.name().length() < 3 || request.name().length() > 255) {
            log.info("Name length not valid");
            throw new PassLengthException("The name must be between 3 and 255 characters long.");
        }

        log.info("creating user");
        User user = userMapper.toEntity(request);
        user.setPassHash(passwordEncoder.encode(request.passHash()));
        user.setRoles(Set.of(Role.BUYER));
        log.info("user created");
        log.info("Saving user");
        userRepository.save(user);
        return userMapper.toResponse(user);
    }

    public AuthResponse loginUser(AuthRequest request) {
        User user = userRepository.findByEmail(request.email()).orElseThrow(() -> new UserNotFoundException("User not found after successful auth"));
        if (loginAttemptService.isBlocked(request.email())) {
            long minutes = loginAttemptService.minutesUntilUnblock(request.email());
            throw new BusinessException("Account blocked. Try again in " + minutes + " minutes.");
        }

        log.info("Starting login for: {}", request.email());
        try {
            if (passwordEncoder.matches(user.getPassword(), request.passHash())) {
                throw new BusinessException("Passwords don't match");
            }
            loginAttemptService.loginSucceeded(request.email());
        } catch (BadCredentialsException ex) {
            log.error("Invalid credentials for user: {}", request.email());
            loginAttemptService.loginFailed(request.email());
        }

        String token = jwtService.generateToken(user);

        return new AuthResponse(user.getId(), token, "Bearer", 86400000);
    }
}