package com.wealth.auth.config;

import java.time.Duration;
import java.time.Instant;
import java.util.List;

import javax.crypto.SecretKey;

import com.wealth.auth.service.DemoUserService;
import com.wealth.common.api.LoginRequest;
import com.wealth.common.api.TokenResponse;
import com.wealth.common.security.JwtConverters;
import com.wealth.common.security.JwtSupport;
import io.jsonwebtoken.Jwts;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.http.HttpStatus;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwtDecoder;
import org.springframework.security.oauth2.jwt.NimbusJwtDecoder;
import org.springframework.security.oauth2.server.resource.authentication.JwtAuthenticationConverter;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.web.server.ResponseStatusException;

@Configuration
@EnableMethodSecurity
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityFilterChain(HttpSecurity http) throws Exception {
        return http
                .csrf(csrf -> csrf.disable())
                .authorizeHttpRequests(authorize -> authorize
                        .requestMatchers("/actuator/health", "/api/auth/login").permitAll()
                        .anyRequest().authenticated())
                .oauth2ResourceServer(oauth2 -> oauth2.jwt(jwt -> jwt.jwtAuthenticationConverter(jwtAuthenticationConverter())))
                .build();
    }

    @Bean
    JwtAuthenticationConverter jwtAuthenticationConverter() {
        return JwtConverters.jwtAuthenticationConverter();
    }

    @Bean
    JwtDecoder jwtDecoder(@Value("${security.jwt.secret}") String secret) {
        SecretKey key = JwtSupport.secretKey(secret);
        return NimbusJwtDecoder.withSecretKey(key)
                .macAlgorithm(MacAlgorithm.HS256)
                .build();
    }

    @Bean
    AuthFacade authFacade(
            DemoUserService demoUserService,
            @Value("${security.jwt.secret}") String secret,
            @Value("${security.jwt.issuer}") String issuer,
            @Value("${security.jwt.ttl-seconds}") long ttlSeconds
    ) {
        return new AuthFacade(demoUserService, secret, issuer, ttlSeconds);
    }

    public static class AuthFacade {

        private final DemoUserService demoUserService;
        private final String secret;
        private final String issuer;
        private final long ttlSeconds;

        public AuthFacade(DemoUserService demoUserService, String secret, String issuer, long ttlSeconds) {
            this.demoUserService = demoUserService;
            this.secret = secret;
            this.issuer = issuer;
            this.ttlSeconds = ttlSeconds;
        }

        public TokenResponse login(LoginRequest request) {
            UserDetails userDetails = demoUserService.loadUserByUsername(request.username());
            if (!demoUserService.matches(request.password(), userDetails.getPassword())) {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "用户名或密码错误");
            }

            Instant now = Instant.now();
            Instant expiresAt = now.plus(Duration.ofSeconds(ttlSeconds));
            List<String> roles = userDetails.getAuthorities().stream()
                    .map(authority -> authority.getAuthority().replace("ROLE_", ""))
                    .toList();

            String token = Jwts.builder()
                    .issuer(issuer)
                    .issuedAt(java.util.Date.from(now))
                    .expiration(java.util.Date.from(expiresAt))
                    .subject(userDetails.getUsername())
                    .claim("roles", roles)
                    .signWith(JwtSupport.secretKey(secret))
                    .compact();
            return new TokenResponse(token, ttlSeconds, userDetails.getUsername(), roles.isEmpty() ? "USER" : roles.getFirst());
        }
    }
}
