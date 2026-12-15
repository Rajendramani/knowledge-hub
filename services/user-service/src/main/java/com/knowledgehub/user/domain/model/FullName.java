package com.knowledgehub.user.domain.model;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;

@Embeddable
public record FullName(
        @Column(name = "first_name", nullable = false, length = 100) String firstName,
        @Column(name = "last_name", nullable = false, length = 100) String lastName) {
    public FullName {
        if (firstName == null || firstName.isBlank())
            throw new IllegalArgumentException("First name cannot be empty");
        if (lastName == null || lastName.isBlank())
            throw new IllegalArgumentException("Last name cannot be empty");
        firstName = firstName.trim();
        lastName = lastName.trim();
    }

    public String fullName() {
        return firstName + " " + lastName;
    }
}
/**
 * Record: immutable ஒரு தடவை உருவாக்கபட்ட பிறகு மாற்ற கூடாது.
 * அப்படி என்றால் Final class use பண்ணலாமே ஏன் Record ? 
 * Final class இல் அனைத்தையும் நாம் தான் எழுத வேண்டும். private field variable, constructor, equals, toString, acccessor. 
 * ஆனால், Record file compile ஆகும் பொது முதல் line இல் மேலே உள்ள அனைத்தையும் உருவாக்குகிறது: final class, private final fields, constructor, accessors (success(), message()), equals(), hashCode(), toString().
 */