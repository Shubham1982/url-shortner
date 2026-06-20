package com.url.urlshortner.controller;

import com.url.urlshortner.domain.RefreshToken;
import com.url.urlshortner.security.JwtTokenProvider;
import com.url.urlshortner.service.AuthService;
import com.url.urlshortner.service.RefreshTokenService;
import com.url.urlshortner.service.dto.AuthRequest;
import com.url.urlshortner.service.dto.AuthResponse;
import com.url.urlshortner.service.dto.TokenRefreshRequest;
import com.url.urlshortner.service.dto.TokenRefreshResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/auth")
@RequiredArgsConstructor
public class AuthController {

    private final AuthService authService;
    private final RefreshTokenService refreshTokenService;
    private final JwtTokenProvider tokenProvider;

    @PostMapping("/login")
    public ResponseEntity<AuthResponse> login(@RequestBody AuthRequest request) {
        return ResponseEntity.ok(authService.login(request));
    }

    @PostMapping("/register")
    public ResponseEntity<Void> register(@RequestBody AuthRequest request) {
        // Enforces ROLE_USER only internally via AuthService
        authService.register(request);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/refreshtoken")
    public ResponseEntity<TokenRefreshResponse> refreshtoken(@RequestBody TokenRefreshRequest request) {
        String requestRefreshToken = request.getRefreshToken();

        return refreshTokenService.findByToken(requestRefreshToken)
                .map(refreshTokenService::verifyExpiration)
                .map(RefreshToken::getUser)
                .map(user -> {
                    String token = tokenProvider.generateTokenFromUsername(user.getUsername());
                    return ResponseEntity.ok(new TokenRefreshResponse(token, requestRefreshToken));
                })
                .orElseThrow(() -> new RuntimeException("Refresh token is not in database!"));
    }
}
