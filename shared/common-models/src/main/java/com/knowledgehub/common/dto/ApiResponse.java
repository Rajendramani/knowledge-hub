package com.knowledgehub.common.dto;

import java.time.Instant;

/**
 * Record: immutable ஒரு தடவை உருவாக்கபட்ட பிறகு மாற்ற கூடாது.
 * அப்படி என்றால் Final class use பண்ணலாமே ஏன் Record ? 
 * Final class இல் அனைத்தையும் நாம் தான் எழுத வேண்டும். private field variable, constructor, equals, toString, acccessor. 
 * ஆனால், Record file compile ஆகும் பொது முதல் line இல் மேலே உள்ள அனைத்தையும் உருவாக்குகிறது: final class, private final fields, constructor, accessors (success(), message()), equals(), hashCode(), toString().
 */
public record ApiResponse<T>(boolean success, String mesage, T data,  Instant timestamp) {

    public static <T> ApiResponse<T> success(T data) {
        return new ApiResponse<>(true, "Request processed successfully", data, Instant.now());
    }

    public static <T> ApiResponse<T> success(String message, T data) {
        return new ApiResponse<>(true, message, data, Instant.now());
    }

    public static <T> ApiResponse<T> error(String message) {
        return new ApiResponse<>(false, message, null, Instant.now());
    }

}