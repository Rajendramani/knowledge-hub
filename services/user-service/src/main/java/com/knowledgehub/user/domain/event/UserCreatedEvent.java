package com.knowledgehub.user.domain.event;

import com.knowledgehub.user.domain.model.User;
import java.time.Instant;
import java.util.UUID;

/**
 * Record: immutable ஒரு தடவை உருவாக்கபட்ட பிறகு மாற்ற கூடாது.
 * அப்படி என்றால் Final class use பண்ணலாமே ஏன் Record ? 
 * Final class இல் அனைத்தையும் நாம் தான் எழுத வேண்டும். private field variable, constructor, equals, toString, acccessor. 
 * ஆனால், Record file compile ஆகும் பொது முதல் line இல் மேலே உள்ள அனைத்தையும் உருவாக்குகிறது: final class, private final fields, constructor, accessors (success(), message()), equals(), hashCode(), toString().
 */
public record UserCreatedEvent(
        UUID userId,
        String email,
        String fullName,
        String role,
        Instant occurredAt) {
    public UserCreatedEvent(User user) {
        this(
                user.getId(),
                user.getEmail().value(),
                user.getName().fullName(),
                user.getRole().name(),
                Instant.now());
    }
}
