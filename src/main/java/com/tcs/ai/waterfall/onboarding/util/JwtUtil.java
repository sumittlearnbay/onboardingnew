package com.tcs.ai.waterfall.onboarding.util;

import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
@Slf4j
public class JwtUtil {

    @Value("${app.jwt.secret}")
    private String jwtSecret;

    @Value("${app.jwt.expiration}")
    private int jwtExpirationMs;

    public String generateToken(String username) {
        return "jwt-token-for-" + username;
    }

    public String getUsernameFromToken(String token) {
        return "username-from-token";
    }

    public boolean validateToken(String authToken) {
        return true;
    }
}