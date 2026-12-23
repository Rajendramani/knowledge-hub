package com.knowledgehub.user.infrastructure.config;

import org.springframework.core.convert.converter.Converter;
import org.springframework.security.authentication.AbstractAuthenticationToken;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationToken;
import org.springframework.security.oauth2.server.resource.authentication.JwtGrantedAuthoritiesConverter;
import org.springframework.stereotype.Component;

import java.util.Collection;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.Stream;

@Component
public class JwtAuthConverter
        implements Converter<Jwt, AbstractAuthenticationToken> {

    private static final Set<String> APPLICATION_ROLES = Set.of("ADMIN", "EDITOR", "VIEWER");

    private final JwtGrantedAuthoritiesConverter defaultConverter = new JwtGrantedAuthoritiesConverter();

    @Override
    public AbstractAuthenticationToken convert(Jwt jwt) {

        Collection<GrantedAuthority> authorities = Stream.concat(
                defaultConverter.convert(jwt).stream(),
                extractRealmRoles(jwt).stream()).collect(Collectors.toSet());

        String username = jwt.getClaimAsString("preferred_username");

        if (username == null || username.isBlank()) {
            username = jwt.getSubject();
        }

        return new JwtAuthenticationToken(
                jwt,
                authorities,
                username);
    }

    private Collection<GrantedAuthority> extractRealmRoles(Jwt jwt) {

        Object realmAccess = jwt.getClaims().get("realm_access");

        if (!(realmAccess instanceof Map<?, ?> realm)) {
            return List.of();
        }

        Object roles = realm.get("roles");

        if (!(roles instanceof Collection<?> roleList)) {
            return List.of();
        }

        Set<GrantedAuthority> authorities = new HashSet<>();

        for (Object role : roleList) {

            if (role instanceof String roleName
                    && APPLICATION_ROLES.contains(roleName)) {

                authorities.add(
                        new SimpleGrantedAuthority(
                                "ROLE_" + roleName));
            }
        }

        return authorities;
    }
}