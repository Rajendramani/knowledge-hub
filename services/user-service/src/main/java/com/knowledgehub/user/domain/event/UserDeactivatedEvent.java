package com.knowledgehub.user.domain.event;

import com.knowledgehub.user.domain.model.User;
import java.time.Instant;
import java.util.UUID;

public record UserDeactivatedEvent(
        UUID userId,
        String email,
        String fullName,
        String reason,
        Instant occurredAt
) {

    public UserDeactivatedEvent(User user) {
        this(
                user.getId(),
                user.getEmail().value(),
                user.getName().fullName(),
                "ADMIN_ACTION",
                Instant.now()
        );
    }
}