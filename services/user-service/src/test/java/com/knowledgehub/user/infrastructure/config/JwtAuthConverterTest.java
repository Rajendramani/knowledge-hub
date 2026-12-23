package com.knowledgehub.user.infrastructure.config;

import java.util.List;
import java.util.Map;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;

class JwtAuthConverterTest {

    private final JwtAuthConverter converter = new JwtAuthConverter();

    @Test
    void shouldConvertEditorRole() {

        Jwt jwt = Jwt.withTokenValue("test-token")
                .header("alg", "RS256")
                .subject("user-123")
                .claim("preferred_username", "john.editor")
                .claim("scope", "openid profile email")
                .claim("realm_access", Map.of(
                        "roles", List.of(
                                "EDITOR",
                                "offline_access",
                                "default-roles-knowledge-hub")))
                .build();

        var authentication = converter.convert(jwt);

        assertThat(authentication.getName())
                .isEqualTo("john.editor");

        assertThat(authentication.getAuthorities())
                .extracting(GrantedAuthority::getAuthority)
                .containsExactlyInAnyOrder(
                        "ROLE_EDITOR",
                        "SCOPE_openid",
                        "SCOPE_profile",
                        "SCOPE_email");
    }
}