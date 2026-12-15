package com.knowledgehub.user.application.dto;


import jakarta.validation.constraints.*;


/**
 * Record: immutable ஒரு தடவை உருவாக்கபட்ட பிறகு மாற்ற கூடாது.
 * அப்படி என்றால் Final class use பண்ணலாமே ஏன் Record ? 
 * Final class இல் அனைத்தையும் நாம் தான் எழுத வேண்டும். private field variable, constructor, equals, toString, acccessor. 
 * ஆனால், Record file compile ஆகும் பொது முதல் line இல் மேலே உள்ள அனைத்தையும் உருவாக்குகிறது: final class, private final fields, constructor, accessors (success(), message()), equals(), hashCode(), toString().
 */
public record CreateUserRequest(
    @NotBlank(message = "Email is required")
    @jakarta.validation.constraints.Email(message = "Invalid email format")
    String email,


    @NotBlank(message = "First name is required")
    @Size(min = 2, max = 100, message = "First name must be 2-100 chars")
    String firstName,


    @NotBlank(message = "Last name is required")
    @Size(min = 2, max = 100, message = "Last name must be 2-100 chars")
    String lastName,


    @NotBlank(message = "Password is required")
    @Size(min = 8, message = "Password must be at least 8 characters")
    String password,


    String role  // Optional, defaults to VIEWER
) {}
