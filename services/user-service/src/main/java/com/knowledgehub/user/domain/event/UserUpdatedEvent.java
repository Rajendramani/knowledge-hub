package com.knowledgehub.user.domain.event;

import com.knowledgehub.user.domain.model.User;
import java.time.Instant;
import java.util.UUID;

public record UserUpdatedEvent(
        UUID userId,
        String email,
        String fullName,
        String role,
        String status,
        String updateType,
        Instant occurredAt
) {

    public UserUpdatedEvent(User user) {
        this(
                user.getId(),
                user.getEmail().value(),
                user.getName().fullName(),
                user.getRole().name(),
                user.getStatus().name(),
                "PROFILE",
                Instant.now()
        );
    }

    public static UserUpdatedEvent roleChange(User user) {
        return new UserUpdatedEvent(
                user.getId(),
                user.getEmail().value(),
                user.getName().fullName(),
                user.getRole().name(),
                user.getStatus().name(),
                "ROLE",
                Instant.now()
        );
    }

    public static UserUpdatedEvent reactivation(User user) {
        return new UserUpdatedEvent(
                user.getId(),
                user.getEmail().value(),
                user.getName().fullName(),
                user.getRole().name(),
                user.getStatus().name(),
                "REACTIVATION",
                Instant.now()
        );
    }
}