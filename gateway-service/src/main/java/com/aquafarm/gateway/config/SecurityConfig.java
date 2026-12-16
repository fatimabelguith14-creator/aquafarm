package com.aquafarm.gateway.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpMethod;
import org.springframework.security.config.annotation.web.reactive.EnableWebFluxSecurity;
import org.springframework.security.config.web.server.ServerHttpSecurity;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.oauth2.jwt.Jwt;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.oauth2.server.resource.authentication.ReactiveJwtAuthenticationConverterAdapter;
import org.springframework.security.web.server.SecurityWebFilterChain;

import java.util.Collection;
import java.util.List;
import java.util.Map;

// Sécurité de toute l'application, placée à l'entrée (gateway)
@Configuration
@EnableWebFluxSecurity
public class SecurityConfig {

    private static final String ADMIN = "ADMIN";
    private static final String TECHNICIEN = "TECHNICIEN";

    @Bean
    public SecurityWebFilterChain securityWebFilterChain(ServerHttpSecurity http) {
        return http
                // Inutile ici : l'authentification se fait par jeton, pas par cookie
                .csrf(csrf -> csrf.disable())
                // Les règles sont lues dans l'ordre : la première qui correspond s'applique
                .authorizeExchange(ex -> ex
                        // Consultation : les deux rôles
                        .pathMatchers(HttpMethod.GET, "/**").hasAnyRole(ADMIN, TECHNICIEN)
                        // Travail du technicien : saisir une mesure, traiter une alerte
                        .pathMatchers(HttpMethod.POST, "/mesure-service/api/mesure").hasAnyRole(ADMIN, TECHNICIEN)
                        .pathMatchers(HttpMethod.PUT, "/alerte-service/api/alerte/*/traiter").hasAnyRole(ADMIN, TECHNICIEN)
                        // Tout le reste (ajout, modification, suppression) : ADMIN seulement
                        .anyExchange().hasRole(ADMIN)
                )
                // Vérifie la signature, l'expiration et l'émetteur du JWT
                .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt ->
                        jwt.jwtAuthenticationConverter(jwtConverter())))
                .build();
    }

    // Indique à Spring où trouver les rôles dans le jeton
    private ReactiveJwtAuthenticationConverterAdapter jwtConverter() {
        JwtAuthenticationConverter converter = new JwtAuthenticationConverter();
        converter.setJwtGrantedAuthoritiesConverter(this::extraireRoles);
        return new ReactiveJwtAuthenticationConverterAdapter(converter);
    }

    // Keycloak range les rôles dans "realm_access": { "roles": ["ADMIN"] }.
    // Spring attend le préfixe ROLE_ : ADMIN devient ROLE_ADMIN.
    private Collection<GrantedAuthority> extraireRoles(Jwt jwt) {
        Map<String, Object> realmAccess = jwt.getClaimAsMap("realm_access");
        if (realmAccess == null || !(realmAccess.get("roles") instanceof Collection<?> roles)) {
            return List.of();
        }
        return roles.stream()
                .<GrantedAuthority>map(role -> new SimpleGrantedAuthority("ROLE_" + role))
                .toList();
    }
}
