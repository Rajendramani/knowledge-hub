package com.knowledgehub.user.domain.model;


import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import java.util.regex.Pattern;


/**
 * Email Value Object - immutable, self-validating.
 * DDD Value Object: equality by value, not identity.
 */
@Embeddable
public record Email(@Column(name = "email", nullable = false, length = 255)String value) {


    private static final Pattern EMAIL_PATTERN =
        Pattern.compile("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");


    // Compact constructor - validates on creation
    public Email {
        if (value == null || value.isBlank()) {
            throw new IllegalArgumentException("Email cannot be empty");
        }
        value = value.toLowerCase().trim();
        if (!EMAIL_PATTERN.matcher(value).matches()) {
            throw new IllegalArgumentException("Invalid email format: " + value);
        }
    }


    @Override
    public String toString() {
        return value;
    }
}
/**
 * Record: immutable ஒரு தடவை உருவாக்கபட்ட பிறகு மாற்ற கூடாது.
 * அப்படி என்றால் Final class use பண்ணலாமே ஏன் Record ? 
 * Final class இல் அனைத்தையும் நாம் தான் எழுத வேண்டும். private field variable, constructor, equals, toString, acccessor. 
 * ஆனால், Record file compile ஆகும் பொது முதல் line இல் மேலே உள்ள அனைத்தையும் உருவாக்குகிறது: final class, private final fields, constructor, accessors (success(), message()), equals(), hashCode(), toString().
 */