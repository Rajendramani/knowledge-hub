package com.knowledgehub.user.application.dto;

import jakarta.validation.constraints.Size;

public record UpdateUserRequest(

    @Size(min = 2, max = 100,
          message = "First name must be 2-100 characters")
    String firstName,

    @Size(min = 2, max = 100,
          message = "Last name must be 2-100 characters")
    String lastName,

    @Size(max = 500,
          message = "Bio must be under 500 characters")
    String bio,

    @Size(max = 500,
          message = "Avatar URL must be under 500 characters")
    String avatarUrl

) {
    public boolean hasAnyUpdate() {
        return firstName != null
            || lastName != null
            || bio != null
            || avatarUrl != null;
    }
}