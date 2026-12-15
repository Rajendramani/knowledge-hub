package com.knowledgehub.common.dto;

import java.util.List;

/**
 * Record: immutable ஒரு தடவை உருவாக்கபட்ட பிறகு மாற்ற கூடாது.
 * அப்படி என்றால் Final class use பண்ணலாமே ஏன் Record ? 
 * Final class இல் அனைத்தையும் நாம் தான் எழுத வேண்டும். private field variable, constructor, equals, toString, acccessor. 
 * ஆனால், Record file compile ஆகும் பொது முதல் line இல் மேலே உள்ள அனைத்தையும் உருவாக்குகிறது: final class, private final fields, constructor, accessors (success(), message()), equals(), hashCode(), toString().
 */
public record PageResponse<T>(
        List<T> content,
        int page,
        int size,
        long totalElements,
        int totalPages,
        boolean first,
        boolean last,
        boolean hasNext,
        boolean hasPrevious) {

    public static <T> PageResponse<T> from(org.springframework.data.domain.Page<T> springPage) {
        return new PageResponse<>(
                springPage.getContent(),
                springPage.getNumber(),
                springPage.getSize(),
                springPage.getTotalElements(),
                springPage.getTotalPages(),
                springPage.isFirst(),
                springPage.isLast(),
                springPage.hasNext(),
                springPage.hasPrevious());
    }
}
